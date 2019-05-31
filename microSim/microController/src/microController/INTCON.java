package microController;

public class INTCON implements Sim {

	public boolean isEnabledGlobal() {
	
		if((reg.fReg[11]>>7 & 0b1) == 1) {
			
			return true;
		}
		else return false;
		
	}

	public boolean isEnabledTimer0() {
		
		if((reg.fReg[11]>>5 & 0b1) == 1 || isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	public boolean isEnabledRB() {
		
		if((reg.fReg[11]>>3 & 0b1 ) == 1 || isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	public boolean isEnabledINT() {
		
		if((reg.fReg[11]>>4 & 0b1) == 1 || isEnabledGlobal()) {
			return true;
		}
		else return false;
		
	}
	
	public boolean isFlagTimer0() {
		
		if((reg.fReg[11]>>2 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	
	public boolean isFlagINT() {
		
		if((reg.fReg[11]>>1 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	
	public boolean isFlagRB() {
		
		if((reg.fReg[11]>>0 & 0b1)==1) {
			return true;
		}
		else return false;
	}
	
	public void setFlagINT() {
		//reg.fReg[11] = reg.fReg[11] | 0x4;
		if(isEnabledINT()) reg.fReg[11] = (byte) (reg.fReg[11] | (1 << 1));
		
	}
	
	public void setFlagRB() {
		//reg.fReg[11] = reg.fReg[11] | 0x4;
		if(isEnabledRB()) reg.fReg[11] = (byte) (reg.fReg[11] | (1 << 0));
		
	}
	
}
