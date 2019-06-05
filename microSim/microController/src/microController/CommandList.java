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
		acc.timer();
		currentC = currentC & 0xFF;
		int wert = reg.wReg;
		
		wert = acc.addiere(currentC, wert);
		
		acc.zeroFlag(wert);
		reg.wReg = wert;
		System.out.println("ADDLW " + reg.wReg);
	}
	/** Subtract W from Value currentC and save in W**/
	public void SUBLW(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = reg.wReg;
		wert = ~ wert & 0xFF;
		
		wert = acc.addiere(currentC, wert);
		
		wert++;
//		if( wert > 255)
//			reg.status.setC(0);
		
		reg.wReg = wert & 0xFF;
		acc.zeroFlag(wert);
		System.out.println("SUBLW");
	}
	public void MOVLW(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		reg.wReg = currentC;
		acc.zeroFlag(reg.wReg);
		System.out.println("MOVLW");
	}
	public void IORLW(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg | currentC;
		acc.zeroFlag(reg.wReg);
		System.out.println("IORLW");
	}
	public void XORLW(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg ^ currentC;
		acc.zeroFlag(reg.wReg);
		System.out.println("XORLW");
	}
	public void ANDLW(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg & currentC;
		acc.zeroFlag(reg.wReg);
		System.out.println("ANDLW");
	}
	
	//----------------------- WF - Operations ----------------//
	/** Add the contents of the W register with register ’f’. 
	 * @param currentC
	 */
	public void ADDWF(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.addiere(reg.wReg, acc.getValue(currentC));
		
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);

		System.out.println("ADDWF");
	}
	/** subtract W register from value of f-reg**/
	public void SUBWF(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
				
		// 1. Inversion of W
		int wert = ~ reg.wReg & 0xFF;
		
		wert = acc.addiere(wert, acc.getValue(currentC));
		
		wert++;
//		if(wert > 255)
//			reg.status.setC(0);
		
		acc.zeroFlag(wert);
		// Save Value
		acc.destinySave(currentC, wert & 0xFF);
		System.out.println("SUBWF");
	}
	public void MOVWF(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		acc.zeroFlag(reg.wReg);
		acc.destinySave(currentC, reg.wReg);
		System.out.println("MOVWF");
	}
	/** AND the W register with register 'f'. **/
	public void ANDWF(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		int wert = reg.wReg & acc.getValue(currentC);
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
		System.out.println("ANDLW");
	}
	/** Inclusive OR W with f **/
	public void IORWF(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		int wert = reg.wReg | acc.getValue(currentC);
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
		System.out.println("IORLW");
	}
	public void XORWF(int currentC) {
		acc.timer();
		currentC = currentC & 0xFF;
		int wert = reg.wReg ^ acc.getValue(currentC);
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
		System.out.println("XORLW");
	}
	

	
	//------------------ Decrement and Increment --------------//
	public void DECFSZ(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.decrement(wert);
		
		if(wert == 0) 
			NOP();

		acc.destinySave(currentC, wert);
		System.out.println("DECFSZ");
	} 
	public void DECF(int currentC) 
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.decrement(wert);
		
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
		System.out.println("DECF");
	}

	public void INCFSZ(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = acc.increment(wert);
		acc.destinySave(currentC, wert);
		if(wert == 0) 
			NOP();
		
		System.out.println("INCFSZ");
	}
	public void INCF(int currentC) 
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		System.out.println("INCF");
		int wert = acc.getValue(currentC);
		wert = acc.increment(wert);
		
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
	}

	//--------------------- Rotation ------------------//
	/**
	 * Rotate Left f through Carry.
	 * @param currentC
	 */
	public void RLF(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = (wert << 1) | reg.status.getC();
		reg.status.setC(wert >> 8);
		
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert & 0xFF);
		System.out.println("RLF");
	}
	/**
	 * Rotate Right f through Carry 
	 * @param currentC
	 */
	public void RRF(int currentC)
	{
		acc.timer();
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		int c = reg.status.getC();
		reg.status.setC(wert & 0b1);
		wert = (wert >> 1 ) | (c << 7);
		
		acc.zeroFlag(wert);
		acc.destinySave(currentC, wert);
		System.out.println("RRF");
	}
	
	//------------------------ Bitwise-Operations ----------------------//
	/** Bit Set F - set Bit at given Position to 1 **/
	public void BSF(int currentC)
	{	
		acc.timer();
		int wert = acc.getValue(currentC);
		
		// Shift to position
		// to set at position
		wert = wert | acc.shiftToPosition(currentC);

		acc.saveF(currentC, wert);
		System.out.println("BSF");
	}
	/** Bit Clear F - set Bit at given Position to 0 **/
	public void BCF(int currentC)
	{
		acc.timer();
		int wert = acc.getValue(currentC);
		
		wert = wert & (~ acc.shiftToPosition(currentC));

		acc.saveF(currentC, wert);
		System.out.println("BCF");
	}
	/** Bit Test f, Skip if Clear. Skip next Command if this bit is 0. **/
	public void BTFSC(int currentC)
	{
		acc.timer();
		int wert = acc.getValue(currentC);
		wert = (wert >> acc.getBitPosition(currentC)) & 1;
		if ( wert == 0)
			NOP();
		
		System.out.println("BTFSC");
	}
	/** Bit  Skip if Set. Skip next Command if this bit is 1. **/
	public void BTFSS(int currentC)
	{
		acc.timer();
		int wert = acc.getValue(currentC);
		wert = (wert >> acc.getBitPosition(currentC)) & 1;
		if (wert == 1)
			NOP();
		
		System.out.println("BTFSS");
	}
	
	
	
	//--------------------------- CALL and GOTO ------------------------//
	public void CALL(int currentC)
	{
		acc.timer2();
		System.out.println("CALL");
		reg.stack.push(reg.getPC()+1);
		
		reg.setPC(currentC & 0x7FF);
	}
	
	public void GOTO(int currentC)
	{
		acc.timer2();
		reg.setPC(currentC & 0x7FF);
		System.out.println("GOTO");
	}
	//---------------- Reset / Clear ---------------//
	public void CLRF(int currentC)
	{
		acc.timer();
		currentC = currentC & 0x7F;
		acc.saveF(currentC, 0);
		reg.status.setZ(1);
		
		System.out.println("CLRF");
	}
	public void CLRW()
	{
		acc.timer();
		reg.wReg = 0;
		reg.status.setZ(1);
		System.out.println("CLRW");
	}
	
	//------------------ Return -------------------//
	public void RETLW(int currentC) 
	{
		acc.timer2();
		reg.wReg = currentC & 0xFF;
		reg.setPC(reg.stack.pop());
		reg.pcDec();
		
		System.out.println("RETLW");
	}
	public void RETURN() 
	{
		acc.timer2();
		System.out.println("RETURN");
		reg.setPC(reg.stack.pop());
		reg.pcDec();
	}
	public void RETFIE() {
		acc.timer2();
		reg.setPC(reg.stack.pop());
		reg.pcDec();
		
		reg.intcon.setGIE(true);
		System.out.println("RETFIE");
	}

	//------------------- Divers ----------------//
	/** Sleep for 5ms **/
	public void SLEEP()
	{
		acc.timer();
		reg.status.set_PD(1);
		reg.status.set_TO(0);
		
		reg.watchdog.SLEEPcount();
			
		System.out.println("SLEEP");
	}
	
		//-------------------------------  --------------------//
		public void MOVF(int currentC)
		{
			acc.timer();
			currentC = currentC & 0xFF;
			
			int wert = acc.getValue(currentC);
			acc.destinySave(currentC, wert);
			
			if(wert == 0){
				reg.status.setZ(1); // z -> 1
			}else if((currentC >> 7 == 1) && wert == reg.fReg[currentC & 0x7F]){
				reg.status.setZ(1);
			}
			else 
				reg.status.setZ(0);
			
			System.out.println("MOVF");
		}
		/** Complement F **/
		public void COMF(int currentC) {
			acc.timer();
			currentC = currentC & 0xFF;
			
			int wert = ~acc.getValue(currentC) & 0xFF;
			
			acc.zeroFlag(wert);
			acc.destinySave(currentC, wert);
			
			System.out.println("COMF");
		}

		public void SWAPF(int currentC) {
			acc.timer();
			currentC = currentC & 0xFF;
			int wert = acc.getValue(currentC);
			
			int swap1 = wert & 0x0F;
			wert = (swap1 << 4) | (wert >> 4);
			
			acc.zeroFlag(wert);
			acc.destinySave(currentC, wert);
			System.out.println("SWAPF");
		}

		public void CLRWDT() {
			acc.timer();
			
			reg.watchdog.resetWD();
			reg.status.set_TO(1);
			reg.status.set_PD(1);
			
			System.out.println("CLRWDT");
		}

		public void NOP() {
			acc.timer();
			System.out.println("NOP");
		}

		
}
