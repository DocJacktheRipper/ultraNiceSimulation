package microController;

class Operations implements Sim{
	
	public Operations(){
	}
	//------------------------ Bank operations -----------------------//
	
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
		
		if(currentC == 0) { // Falsch gedacht???
			reg.fReg[indirect()] = wert;
		}
		else {
			if((currentC >> 7)==0) {
				reg.wReg = wert;
			} else {
				reg.fReg[getBank(currentC)] = wert;
			}
		}
	}
	/**
	 * Get content at f-Register, based on Bank.
	 * @param currentC Operation 
	 * @return content of fReg at Position of currentC
	 */
	int getValue(int currentC) {
		watchdog.count();
		currentC = currentC & 0xFF;
		
		if(currentC == 0) {
			currentC = indirect(); // Bisher noch ohne Rücksicht auf ind-Bank-Adressierung
		}
		//currentC = (reg.status.getRP0()<<7) | currentC;
		currentC = getBank(currentC);
		

		return reg.fReg[currentC];
	}
	int getBank(int direction) {
		watchdog.count();
		if (reg.status.getRP0() == 0) {
			return (direction & 0x7F); //Bank0
		}
		return (direction | 0x80); // Bank 1
	}
	
	//------------------------ Addition operations -----------------------//
	/**
	 * Addiere die zwei übergebene Werte. Setze falls nötig Carry-Flag oder DC.
	 * @param summand Summand 1
	 * @param wert Summand 2
	 * @return Summe von summand und wert
	 */
	int addiere(int summand, int wert) {
		watchdog.count();
		
		wert = addHex1(summand, wert) + addHex2(summand, wert);
		if (wert > 255) {
			wert = wert & 0xFF;
		}
		// TODO überprüfe ob richtig gerechnet wird //
//		wert = summand + wert;
//		if (wert > 255) {
//			// Set bit 0(Carry) of status-reg to "1" to signal an overflow
//			reg.status.setC(1);
//			//wert = wert - 0xFF;
//			wert = wert & 0xFF;
//		} else {
//			reg.status.setC(0);
//		}
		if(wert == 0) {
			reg.status.setZ(1);
		} else
			reg.status.setZ(0);
		return wert;
	}
	private int addHex1(int sum1, int sum2) {
		watchdog.count();
		sum1 = (sum1 & 0x0F) + (sum2 & 0x0F);
		if(sum1 - 0x0F > 0)
			reg.status.setDC(1);
		else 
			reg.status.setDC(0);
		return sum1;
	}
	private int addHex2(int sum1, int sum2) {
		watchdog.count();
		sum1 = (sum1 & 0xF0) + (sum2 & 0xF0);
		if(sum1 - 0xF0 > 0) 
			reg.status.setC(1);
		else 
			reg.status.setC(0);
		return sum1;
	}
	

	//------------------------ In-/Decrement -----------------------//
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
	
	//------------------------ Bit operations -----------------------//
	/**
	 * Get Value between 0 and 7 for Bit-Operations.
	 * @param currentC Command-word
	 * @return bit 7-9 of the parameter
	 */
	int getBitPosition(int currentC) {
		return (currentC & 0x380) >> 7;
	}
	/**
	 * Shift a set bit to position of which the Bit shall be changed. 
	 * @param currentC the Command to declare where to find the Bit
	 * @return a value with only one "1" in binary code
	 */
	int shiftToPosition(int currentC) {
		watchdog.count();
		
		int bit = 1;
		bit = bit << getBitPosition(currentC);
//		for (int i=0; i < getBitPosition(currentC); i++) {
//			bit = bit << 1;
//		}
		return bit;
	}
}
