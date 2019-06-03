package microController;

public class INTCON implements Sim {

	public boolean isEnabledGlobal() {
	
		if((reg.fReg[11]>>7 & 0b1) == 1) {
			
			return true;
		}
		else return false;
		
	}
	// !!! (Seite 48 : "Individual interrupts can be disabled  through  their  corresponding  enable  bits  in INTCON register")
	public boolean isEnabledTimer0() {
					// !!! Aus LST 8 ist zu entnehmen, dass Global bei 0 ALLES disabled, und nur bei 1 überhaupt was gemacht wird 
		if((reg.fReg[11]>>5 & 0b1) == 1 && isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	public boolean isEnabledRB() {
		
		if((reg.fReg[11]>>3 & 0b1 ) == 1 && isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	public boolean isEnabledINT() {
		
		if((reg.fReg[11]>>4 & 0b1) == 1 && isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	/****************** Checks for Flags ********************/
	public boolean isFlag_TOIF() {
		
		if((reg.fReg[11]>>2 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	public boolean isFlag_INTF() {
		
		if((reg.fReg[11]>>1 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	public boolean isFlag_RBIF() {
		
		if((reg.fReg[11]>>0 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	
	/**************** Set Flags *********************/
	public void setFlag_INTF() {
		if(isEnabledINT()) reg.fReg[11] = (byte) (reg.fReg[11] | (1 << 1));
	}
	public void setFlag_RBIF() {
		if(isEnabledRB()) reg.fReg[11] = (byte) (reg.fReg[11] | (1 << 0));
	}
	public void setFlag_TOIF() {
		if(isEnabledRB()) reg.fReg[11] = (byte) (reg.fReg[11] | (1 << 2));
	}
	public void setGIE(boolean enable) {
		if(enable) 
			reg.fReg[11] = reg.fReg[11] | (1 << 7);
		else
			reg.fReg[11] = (byte) (reg.fReg[11] & ~(1 << 7));
	}
	
	/*** All Interrupts ***/
	void interrupt() {
		setGIE(false);
		reg.stack.push(reg.pc);
		reg.setPC(0x4);
		GUI.setBreakPoint(); // TODO right?
	}
}
