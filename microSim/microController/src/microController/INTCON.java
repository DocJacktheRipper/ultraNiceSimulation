package microController;

public class INTCON implements Sim {

	public boolean isEnabledGlobal() {
	
		if((reg.fReg[11]>>7 & 0b1) == 1) {
			
			return true;
		}
		else return false;
		
	}
	
	public boolean isEnabledTimer0() {
		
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
		if(isEnabledINT()) {
			reg.fReg[11] = (reg.fReg[11] | (1 << 1)) & 0xFF;
			reg.fReg[11+0x80] = (reg.fReg[11] | (1 << 1)) & 0xFF;
			interrupt();
		}
	}
	public void setFlag_RBIF() {
		if(isEnabledRB()) {
			reg.fReg[11] = (reg.fReg[11] | (1 << 0)) & 0xFF;
			reg.fReg[11+0x80] = (reg.fReg[11] | (1 << 0)) & 0xFF;
			interrupt();
		}	 
	}
	public void setFlag_TOIF() {
		if(isEnabledTimer0()) {
			reg.fReg[11] = (reg.fReg[11] | (1 << 2)) & 0xFF;
			reg.fReg[11+0x80] = (reg.fReg[11] | (1 << 2)) & 0xFF;
			interrupt();
		}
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
		reg.stack.push(reg.pc +1);
		reg.setPC(0x4);
		GUI.setBreakPoint(); // TODO right?
    	GUI.lst.requestFocus();
		GUI.lst.getSelectionModel().select(Sim.zeilen[Sim.reg.getPC()]);
	}
}
