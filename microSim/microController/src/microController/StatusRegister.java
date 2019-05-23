package microController;

/**
 * Status Register at Position 3 in fReg. 
 * @author sebas
 *
 */
public class StatusRegister implements Sim 
{
	//------------------------ C/DC - CarryFlag / Digit Carry -----------------------//
	/**
	 *  Set Carry-Flag to 0 or 1, depending on parameter
	 * @param bit true = 1, false = 0
	 */
	void setC(int bit) {
		watchdog.count();
		if(bit==1) {
			reg.fReg[3] = reg.fReg[3] | 0b1;
			reg.fReg[3+0x80] = reg.fReg[3+0x80] | 0b1;// Setze Carry-Flag auf 1
		}else if(bit==0) {
			reg.fReg[3] = reg.fReg[3] & 0xFFFE;
			reg.fReg[3+0x80] = reg.fReg[3+0x80] & 0xFFFE;// Setze Carry-Flag auf 0
		}
		else {
			System.out.println("Carry-Flag kritischer Fehler!!!!!!1!11!");
		}
	}
	/** Get CarryFlag**/
	int getC() {
		return reg.fReg[3] & 0b1;
	}
	
	 
	/**
	 * Set DC (2) to 0 or 1, depending on parameter
	 * @param bit 1 or 0
	 */
	void setDC(int bit) {
		watchdog.count();
		if(bit==1) {
			reg.fReg[3] = reg.fReg[3] | 0b10;
			reg.fReg[3+0x80] = reg.fReg[3+0x80] | 0b10;// Setze Carry-Flag auf 1
		}else if(bit==0) {
			reg.fReg[3] = reg.fReg[3] & ~0b10; 
			reg.fReg[3+0x80] = reg.fReg[3+0x80] & ~0b10;// Setze Carry-Flag auf 0
		}
		else {
			System.out.println("Carry-Flag kritischer Fehler!!!!!!1!11!");
		}
	}
	int getDC() {
		return (reg.fReg[3] >> 1) & 0b1;
	}
	
	//------------------------ Z - Bit  -----------------------//
		/** Set bit 2 (Zero-Flag) of Status-Register to 1**/
	void setZ(int i) {
		watchdog.count();
		if(i==1) {
			reg.fReg[3] = reg.fReg[3] | 0b100;
			reg.fReg[3+0x80] = reg.fReg[3+0x80] | 0b100;// Setze Zero-Flag auf 1
		}else if(i==0) {
			reg.fReg[3] = reg.fReg[3] & ~0b100;
			reg.fReg[3+0x80] = reg.fReg[3+0x80] & ~0b100;// Setze Zero-Flag auf 0
		}		
	}
	/** Get bit 2 (Z) of Status-Register**/
	int getZ() {
		return (reg.fReg[3] & 0b100)>>2;
	}	
	
	//------------------------ Time - Bit  -----------------------//
		/**
		 * Set Power-down (3) bit to 1 or 0. 
		 * "1" means Power on, "0" means shutdown.
		 * @param bit "0" or "1"
		 */
		void set_PD(int bit) {
			watchdog.count();
			if(bit==1) {
				reg.fReg[3] = reg.fReg[3] | 0b1000;
				reg.fReg[3] = reg.fReg[3] | 0b1000;// Set Bit 3 
			}else if(bit==0) {
				reg.fReg[3] = reg.fReg[3] & ~0b1000;
				reg.fReg[3+0x80] = reg.fReg[3+0x80] & ~0b1000;
			}
		}
		int getPD() {
			return (reg.fReg[3] >> 3) & 0b1;
		}
		/**
		 * Set Time-out bit (4) to 1 or 0. 
		 * When set to 0, this means, WatchDog occurred a time-out.
		 * @param bit "0" or "1"
		 */
		void set_TO(int bit) {
			watchdog.count();
			if(bit==1) {
				reg.fReg[3] = reg.fReg[3] | 0x10;
				reg.fReg[3+0x80] = reg.fReg[3+0x80] | 0x10;// Set Bit 3 
			}else if(bit==0) {
				reg.fReg[3] = reg.fReg[3] & ~0x10; 
				reg.fReg[3+0x80] = reg.fReg[3+0x80] & ~0x10;
			}
		}
		int getTO() {
			return (reg.fReg[3] >> 4) & 0b1;
		}
	
	//------------------------ RP0 - Bit (Bank)  -----------------------//
	/** Set bit 5 (RP0) of Status-Register to parameter.**/
	void setRP0(int i) {
		watchdog.count();
		if(i==1) {
			reg.fReg[3] = reg.fReg[3] | 0x20; 
			reg.fReg[3+0x80] = reg.fReg[3+0x80] | 0x20; 
		}else if(i==0) {
			reg.fReg[3] = reg.fReg[3] & ~0x20; 
			reg.fReg[3+0x80] = reg.fReg[3+0x80] & ~0x20; 
		}
	}
	/** Get bit 5 (RP0) of Status-Register to determine whether Bank 0 or 1 is affected**/
	int getRP0() {
		return (reg.fReg[3] >>5) & 0b1;
	}
	
}
