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
			} else {
				currentC = (reg.status.getRP0()<<7) | currentC;
			}
			reg.fReg[currentC] = wert;
		}
	}
	int getValue(int currentC) {
		watchdog.count();
		currentC = currentC & 0xFF;
		if((currentC >> 7)==0) {
			return reg.wReg;
		}
		else {
			if(currentC == 0) {
				currentC = indirect();
			} else {
				currentC = (reg.status.getRP0()<<7) | currentC;
			}
			return reg.fReg[currentC];
		}
	}
	
	
	
	
	int addiere(int summand, int wert) {
		watchdog.count();
		wert = summand + wert;
		if (wert > 255) {
			// Set bit 0(Carry) of status-reg to "1" to signal an overflow
			reg.status.setC(true);
			//wert = wert - 0xFF;
			wert = wert & 0xFF;
		} else {
			reg.status.setC(false);
		}
		if(wert == 0) {
			reg.status.setZ();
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
