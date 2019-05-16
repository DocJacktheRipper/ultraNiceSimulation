package microController;

public class StatusRegister implements Sim 
{
	/** Set bit 2 (z) of Status-Register to 1**/
	void setRP0() {
		watchdog.count();
		reg.fReg[3] = reg.fReg[3] | 0x10;
	}
	int getRP0() {
		return (reg.fReg[3] & 0x10)>>5;
	}
	
	/** Set bit 2 (z) of Status-Register to 1**/
	void setZ() {
		watchdog.count();
		reg.fReg[3] = reg.fReg[3] | 0b100;
	}
	int getZ() {
		return (reg.fReg[3] & 0b100)>>2;
	}
	
	
	/**
	 *  Set Carry-Flag to 0 or 1, depending on parameter
	 * @param bit true = 1, false = 0
	 */
	void setC(boolean bit) {
		watchdog.count();
		if(bit) {
			reg.fReg[3] = reg.fReg[3] | 0b1; // Setze Carry-Flag auf 1
		}else {
			reg.fReg[3] = reg.fReg[3] & 0xFFFE; // Setze Carry-Flag auf 0
		}
	}
	void setC(int bit) {
		watchdog.count();
		if(bit==1) {
			reg.fReg[3] = reg.fReg[3] | 0b1; // Setze Carry-Flag auf 1
		}else if(bit==0) {
			reg.fReg[3] = reg.fReg[3] & 0xFFFE; // Setze Carry-Flag auf 0
		}
		else {
			System.out.println("Carry-Flag kritischer Fehler!!!!!!1!11!");
		}
	}
	int getC() {
		return reg.fReg[3] & 0b1;
	}
	
}
