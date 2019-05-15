package microController;

class Operations implements Sim{
	
	public Operations(){
	}
	
	/** If direction is 0, get back direction saved by indirect.**/
	int indirect() {
		return reg.fReg[4];
	}
	/**
	 * Saves second parameter in direction chosen by first parameter.
	 * @param currentC
	 * @param wert
	 */
	void destinySave(int currentC, int wert) 
	{
		watchdog.count();
		currentC = currentC & 0xFF;
		if((currentC >> 7)==0) {
			reg.wReg = wert;
		}
		else {
			if(currentC == 0) {
				currentC = indirect();
			}
			reg.fReg[currentC] = wert;
		}
	}
	/** Set bit 2 (z) of Status-Register to 1**/
	void setZ() {
		watchdog.count();
		reg.fReg[3] = reg.fReg[3] | 0b100;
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
	int addiere(int summand, int wert) {
		watchdog.count();
		wert = summand + wert;
		if (wert > 255) {
			// Set bit 0(Carry) of status-reg to "1" to signal an overflow
			setC(true);
			//wert = wert - 0xFF;
			wert = wert & 0xFF;
		} else {
			setC(false);
		}
		if(wert == 0) {
			setZ();
		}
		return wert;
	}
	
	
	/**
	 * Increments parameter and return. If this occurred a 
	 * value bigger than 16 bit, return 0.
	 * @param wert
	 * @return decrement or 0
	 */
	int increment(int wert) {
		watchdog.count();
		wert++;
		if(wert == 255)
			wert = 0;
		
		return wert;
	}
	/**
	 * Decrements parameter and return. If this occurred a 
	 * value less than 0 bit, return max value = 255.
	 * @param wert
	 * @return decrement or 255
	 */
	int decrement(int wert) {
		watchdog.count();
		wert--;
		if(wert<0) 
			wert=255;
		return wert;
	}
}
