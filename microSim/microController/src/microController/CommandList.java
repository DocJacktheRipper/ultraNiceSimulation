package microController;

public class CommandList implements Sim
{
	Operations acc;
	public CommandList()
	{
		acc = new Operations();
	}
	
	//---------------- File-Register Operations -----------//
	
	//---------------- LW - Operations, direct Value --------------------//
	public void ADDLW(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		int wert = reg.wReg;
		
		wert = acc.addiere(currentC, wert);
		
		reg.wReg = wert;
		System.out.println("ADDLW " + reg.wReg);
	}
	/** Subtract W from Value currentC and save in W**/
	public void SUBLW(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = reg.wReg;
		wert = ~ wert;
		wert = wert & 0xFF;
		
		wert = acc.addiere(currentC, wert);
		
		wert++;
		if( wert > 255)
			reg.status.setC(0);
		reg.wReg = wert & 0xFF;
		System.out.println("SUBLW");
	}
	public void MOVLW(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		reg.wReg = currentC;
		System.out.println("MOVLW");
	}
	public void IORLW(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg | currentC;
		System.out.println("IORLW");
	}
	public void XORLW(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg ^ currentC;
		System.out.println("XORLW");
	}
	public void ANDLW(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg & currentC;
		System.out.println("ANDLW");
	}
	
	//----------------------- WF - Operations ----------------//
	/** Add the contents of the W register with register ’f’. 
	 * @param currentC
	 */
	public void ADDWF(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.addiere(reg.wReg, acc.getValue(currentC));
		
		//currentC = acc.getBank(currentC);
		acc.destinySave(currentC, wert);

		System.out.println("ADDWF");
	}
	/** subtract W register from value of f-reg**/
	public void SUBWF(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		int f = acc.getBank(currentC);
				
		// 1. Inversion of W
		int wert = ~ reg.wReg;
		
		wert = acc.addiere(wert, reg.fReg[f]);
		
		wert++;
		if(wert > 255)
			reg.status.setC(0);
		
		// Save Value
		acc.destinySave(currentC, wert);
		System.out.println("SUBWF");
	}
	public void MOVWF(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		reg.fReg[acc.getBank(currentC)] = reg.wReg;
		System.out.println("MOVWF");
	}
	/** AND the W register with register 'f'. **/
	public void ANDWF(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		int wert = reg.wReg & acc.getValue(currentC);
		acc.destinySave(currentC, wert);
		System.out.println("ANDLW");
	}
	/** Inclusive OR W with f **/
	public void IORWF(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		int wert = reg.wReg | acc.getValue(currentC);
		acc.destinySave(currentC, wert);
		System.out.println("IORLW");
	}
	public void XORWF(int currentC) {
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		int wert = reg.wReg ^ acc.getValue(currentC);
		acc.destinySave(currentC, wert);
		System.out.println("XORLW");
	}
	
	//--------------------------- CALL and GOTO ------------------------//
	public void CALL(int currentC)
	{
		System.out.println("CALL");
		reg.stack.push(reg.pc);
		reg.pc = currentC & 0x7FF;
		reg.pc--;
		reg.timer0.countTMR0();
	}
	
	public void GOTO(int currentC)
	{
		reg.pc = (currentC & 0x7FF);
		System.out.println("GOTO");
		reg.pc--;
		reg.timer0.countTMR0();
	}

	
	//------------------ Decrement and Increment --------------//
	public void DECFSZ(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.decrement(wert);
		acc.destinySave(currentC, wert);
		if(wert == 0) 
			reg.pc++;
		
		System.out.println("DECFSZ");
	} 
	public void DECF(int currentC) 
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.decrement(wert);
		acc.destinySave(currentC, wert);
		
		System.out.println("DECF");
	}

	public void INCFSZ(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.increment(wert);
		acc.destinySave(currentC, wert);
		if(wert == 0) 
			reg.pc++;
		
		System.out.println("INCFSZ");
	}
	public void INCF(int currentC) 
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		System.out.println("INCF");
		int wert = acc.getValue(currentC);
		wert = acc.increment(wert);
		
		acc.destinySave(currentC, wert);
		
	}

	//--------------------- Rotation ------------------//
	/**
	 * Rotate Left f through Carry.
	 * @param currentC
	 */
	public void RLF(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = (wert << 1) | reg.status.getC();
		reg.status.setC(wert >> 8);
		acc.destinySave(currentC, wert & 0xFF);
		
		System.out.println("RLF");
	}
	/**
	 * Rotate Right f through Carry 
	 * @param currentC
	 */
	public void RRF(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		int c = reg.status.getC();
		reg.status.setC(wert & 0b1);
		wert = (wert >> 1 ) | (c << 7);
		
		acc.destinySave(currentC, wert);
		
		System.out.println("RRF");
	}
	
	//------------------------ Bitwise-Operations ----------------------//
	/** Bit Set F - set Bit at given Position to 1 **/
	public void BSF(int currentC)
	{	
		reg.timer0.countTMR0();
		int wert = acc.getValue(currentC);
		
		// Shift to position
		// to set at position
		wert = wert | acc.shiftToPosition(currentC);

		acc.destinySave(currentC, wert);
		System.out.println("BSF");
	}
	/** Bit Clear F - set Bit at given Position to 0 **/
	public void BCF(int currentC)
	{
		reg.timer0.countTMR0();
		int wert = acc.getValue(currentC);
		
		// Shift to position and invert 
		// to clear at Position
		wert = wert & (~ acc.shiftToPosition(currentC));

		acc.destinySave(currentC, wert);
		System.out.println("BCF");
	}
	/** Bit Test f, Skip if Clear. Skip next Command if this bit is 0. **/
	public void BTFSC(int currentC)
	{
		reg.timer0.countTMR0();
		int wert = acc.getValue(currentC);
		wert = (wert >> acc.getBitPosition(currentC)) & 1;
		if ( wert == 0)
			reg.pc++;
		System.out.println("BTFSC");
	}
	/** Bit  Skip if Set. Skip next Command if this bit is 1. **/
	public void BTFSS(int currentC)
	{
		reg.timer0.countTMR0();
		int wert = acc.getValue(currentC);
		wert = (wert >> acc.getBitPosition(currentC)) & 1;
		if (wert == 1)
			reg.pc++;
		System.out.println("BTFSS");
	}
	
	//---------------- Reset / Clear ---------------//
	public void CLRF(int currentC)
	{
		reg.timer0.countTMR0();
		currentC = currentC & 0x7F;
		reg.fReg[acc.getBank(currentC)] = 0;
		reg.status.setZ(1);
		System.out.println("CLRF");
	}
	public void CLRW()
	{
		reg.timer0.countTMR0();
		reg.wReg = 0;
		reg.status.setZ(1);
		System.out.println("CLRW");
	}
	
	//------------------ Return -------------------//
	public void RETLW(int currentC) 
	{
		reg.timer0.countTMR0();
		System.out.println("RETLW");
		MOVLW(currentC);
		reg.pc = reg.stack.pop();
	}
	public void RETURN() 
	{
		reg.timer0.countTMR0();
		System.out.println("RETURN");
		reg.pc = reg.stack.pop();
	}

	//------------------- Divers ----------------//
		/** Sleep for 5ms **/
		public void SLEEP()
		{
			((Watchdog) watchdog).resetWD();
			
			System.out.println("SLEEP");
		}
		//-------------------------------  --------------------//
		public void MOVF(int currentC)
		{
			reg.timer0.countTMR0();
			currentC = currentC & 0xFF;
			
			int wert = acc.getBank(currentC);
			acc.destinySave(currentC, wert);
			reg.status.setZ(1);
			
			System.out.println("MOVF");
		}
		/** Complement F **/
		public void COMF(int currentC) {
			reg.timer0.countTMR0();
			currentC = currentC & 0xFF;
			
			int wert = ~ acc.getValue(currentC);
			acc.destinySave(currentC, wert);
			
			System.out.println("COMF");
		}

		public void SWAPF(int currentC) {
			reg.timer0.countTMR0();
			currentC = currentC & 0xFF;
			int wert = acc.getValue(currentC);
			
			int swap1 = wert & 0x0F;
			wert = wert >> 4;
			wert = (swap1 << 4) | wert;
			
			acc.destinySave(currentC, wert);
		}
}
