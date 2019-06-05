package microController;

class Operations implements Sim{
	
	public Operations(){
	}
	//------------------------ Bank operations -----------------------//
	
	/** If direction is 0, get back direction saved by indirect.**/
	int indirect() {
		return reg.fReg[4];
	}
	void synchrFSR(int currentC, int wert) {
		reg.fReg[currentC & ~0x80] = wert;
		reg.fReg[currentC | 0x80] = wert;
	}
	
	/**
	 * Saves second parameter in direction chosen by first parameter.
	 * @param currentC
	 * @param wert
	 */
	void destinySave(int currentC, int wert) 
	{
		currentC = currentC & 0xFF;
		
		if((currentC >> 7)==0) { 
			reg.wReg = wert; 
			return; 
		}
		
		if( (currentC & 0x7F) < 0xB) {
			switch( currentC & 0x7F) {
			case 0:
				reg.fReg[indirect()] = wert;
				return;
			case 2:
			case 3:
			case 4:
			case 10:
			case 11:
				synchrFSR(currentC, wert);
				return;
			default:
				reg.fReg[getBank(currentC)] = wert;
				return;
			}
		}
		
		reg.fReg[currentC & 0x7F] = wert;
	}
	
	void saveF(int currentC, int wert) 
	{
		currentC = currentC & 0xFF;
		
		if( (currentC & 0x7F) < 0xB) {
			switch( currentC & 0x7F) {
			case 0:
				reg.fReg[indirect()] = wert;
				return;
			case 2:
			case 3:
			case 4:
			case 10:
			case 11:
				synchrFSR(currentC, wert);
				return;
			default:
				reg.fReg[getBank(currentC)] = wert;
				return;
			}
		}
		reg.fReg[currentC & 0x7F] = wert;
	}
	/**
	 * Get content at f-Register, based on Bank.
	 * @param currentC Operation 
	 * @return content of fReg at Position of currentC
	 */
	int getValue(int currentC) {
		currentC = currentC & 0xFF;
		
		if( (currentC & 0x7F) < 0xB) {
			switch( currentC & 0x7F) {
			case 0:
				return reg.fReg[indirect()];
			case 2:
			case 3:
			case 4:
			case 10:
			case 11:
				return reg.fReg[currentC & 0x7F];
			default:
				return reg.fReg[getBank(currentC)];
			}
		}
		
		return reg.fReg[currentC & 0x7F];
	}
	
	int getBank(int direction) {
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
	int addiere(int summand, int wert) 
	{		
		wert = addHex1(summand, wert) + addHex2(summand, wert);
		if (wert > 255) {
			wert = wert & 0xFF;
		}
		
		zeroFlag(wert);
		return wert;
	}
	private int addHex1(int sum1, int sum2) 
	{
		sum1 = (sum1 & 0x0F) + (sum2 & 0x0F);
		if(sum1 - 0x0F > 0)
			reg.status.setDC(1);
		else 
			reg.status.setDC(0);
		return sum1 & 0xF;
	}
	private int addHex2(int sum1, int sum2) 
	{	
		sum1 = (sum1 & 0xF0) + (sum2 & 0xF0) + (reg.status.getDC() << 4);
		if(sum1 - 0xF0 > 0) 
			reg.status.setC(1);
		else 
			reg.status.setC(0);
		return sum1 & 0xF0;
	}
	
	void zeroFlag(int wert) {
		if(wert == 0)
			reg.status.setZ(1);
		else
			reg.status.setZ(0);
	}
	

	//------------------------ In-/Decrement -----------------------//
	/**
	 * Increments parameter and return. If this occurred a 
	 * value bigger than 16 bit, return 0.
	 * @param wert
	 * @return decrement or 0
	 */
	int increment(int wert) {
		
		wert++;
		if(wert == 255)
			wert = 0;
		zeroFlag(wert);
		return wert;
	}
	/**
	 * Decrements parameter and return. If this occurred a 
	 * value less than 0 bit, return max value = 255.
	 * @param wert
	 * @return decrement or 255
	 */
	int decrement(int wert) {
		
		wert--;
		if(wert<0) 
			wert=255;
		zeroFlag(wert);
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
		int bit = 1;
		bit = bit << getBitPosition(currentC);
		return bit;
	}
	
	void timer() {
		reg.pcInc();
		reg.timer0.countTMR0();
		reg.watchdog.count();
	}
	void timer2() {
		reg.pcInc();
		reg.timer0.countTMR0();
		reg.watchdog.count();
		reg.timer0.countTMR0();
		reg.watchdog.count();
	}
}
