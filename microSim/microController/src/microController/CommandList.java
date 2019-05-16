package microController;

public class CommandList implements Sim
{
	Operations acc;
	public CommandList()
	{
		acc = new Operations();
	}
	
	// Interne Methoden zum Überprüfen und setzen
	private int getBank(int direction) {
		if ((reg.fReg[3] & 0x20) == 0) {
			return (direction & 0x7F); //Bank0
		}
		return (direction | 0x80); // Bank 1
	}
	

	
	// File-Register Operations
	public void MOVWF(int currentC) {
		currentC = currentC & 0xFF;
		reg.fReg[getBank(currentC)] = reg.wReg;
		System.out.println("MOVWF");
	}
	public void MOVLW(int currentC)
	{
		currentC = currentC & 0xFF;
		reg.wReg = currentC;
		System.out.println("MOVLW " + reg.wReg);
	}
	
	public void ADDLW(int currentC)
	{
		currentC = currentC & 0xFF;
		int wert = reg.wReg;
		
		wert = acc.addiere(currentC, wert);
		
		reg.wReg = wert;
		System.out.println("ADDLW " + reg.wReg);
	}
	/** Subtract W from Value currentC and save in W**/
	public void SUBLW(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = reg.wReg;
		wert = ~ wert;
		wert = wert & 0xFF;
		
		wert = acc.addiere(currentC, wert);
		
		wert++;
		if( wert > 255)
			reg.status.setC(false);
		reg.wReg = wert & 0xFF;
		System.out.println("SUBLW" + reg.wReg);
	}
	
	public void ADDWF(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = acc.addiere(reg.wReg, reg.fReg[currentC]);
		
		currentC = getBank(currentC);
		acc.destinySave(currentC, wert);

		System.out.println("ADDWF");
	}
	/** subtract W register from value of f-reg**/
	public void SUBWF(int currentC)
	{
		currentC = currentC & 0xFF;
		int f = getBank(currentC);
				
		// 1. Inversion of W
		int wert = ~ reg.wReg;
		
		wert = acc.addiere(wert, reg.fReg[f]);
		
		wert++;
		if(wert > 255)
			reg.status.setC(false);
		
		// Save Value
		acc.destinySave(currentC, wert);
		System.out.println("SUBWF");
	}
	
	

	public void CALL(int currentC)
	{
		System.out.println("CALL");
		reg.stack.push(reg.pc);
		reg.pc = currentC & 0x7FF;
	}
	
	public void GOTO(int currentC)
	{
		reg.pc = (currentC & 0x7FF);
		System.out.println("GOTO");
		System.out.println(reg.pc);
		reg.pc--;
	}

	public void MOVF(int currentC)
	{
		currentC = currentC & 0xFF;
		
		if((currentC & 0x880) == 0x880) {
			
		}
		
		System.out.println("MOVF");
	}

	

	public void DECFSZ(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = reg.fReg[currentC];
		wert = acc.decrement(wert);
		acc.destinySave(currentC, wert);
		if(wert == 0) 
			reg.pc++;
		
		System.out.println("DECFSZ");
	} 
	public void DECF(int currentC) {
		currentC = currentC & 0xFF;
		
		int wert = reg.fReg[currentC];
		wert = acc.decrement(wert);
		acc.destinySave(currentC, wert);
		
		System.out.println("DECF");
	}

	public void INCFSZ(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = reg.fReg[currentC];
		wert = acc.increment(wert);
		acc.destinySave(currentC, wert);
		if(wert == 0) 
			reg.pc++;
		
		System.out.println("INCFSZ");
	}
	public void INCF(int currentC) {
		currentC = currentC & 0xFF;
		
		System.out.println("DECFSZ");
		int wert = reg.fReg[currentC];
		wert = acc.increment(wert);
		
		acc.destinySave(currentC, wert);
		
	}

	public void RLF(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		wert = (wert << 1) | reg.status.getC();
		reg.status.setC(wert >> 8);
		acc.destinySave(currentC, wert);
		
		System.out.println("RLF");
	}
	public void RRF(int currentC)
	{
		currentC = currentC & 0xFF;
		
		int wert = acc.getValue(currentC);
		int c = reg.status.getC();
		reg.status.setC(wert & 0b1);
		wert = (wert >> 1 ) | (c << 7);
		
		acc.destinySave(currentC, wert);
		
		System.out.println("RRF");
	}
	
	
	public void BSF(int currentC)
	{
		System.out.println("BSF");
	}
	public void BCF(int currentC)
	{
		System.out.println("BCF");
	}
	public void BTFSC(int currentC)
	{
		System.out.println("BTFSC");
	}
	public void BTFSS(int currentC)
	{
		System.out.println("BTFSS");
	}
	
	
	public void SLEEP()
	{
		System.out.println("SLEEP");
	}
	public void CLRF(int currentC)
	{
		currentC = currentC & 0xFF;
		reg.fReg[currentC] = 0;
		System.out.println("CLRF");
	}
	public void CLRW()
	{
		reg.wReg = 0;
		System.out.println("CLRW");
	}

	
	public void IORLW(int currentC) {
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg | currentC;
		System.out.println("IORLW");
	}
	public void XORLW(int currentC) {
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg ^ currentC;
		System.out.println("XORLW");
	}
	public void ANDLW(int currentC) {
		currentC = currentC & 0xFF;
		reg.wReg = reg.wReg & currentC;
		System.out.println("ANDLW");
	}
	

	public void RETLW(int currentC) {
		System.out.println("RETLW");
		MOVLW(currentC);
		reg.pc = reg.stack.pop();
	}
	public void RETURN() {
		System.out.println("RETURN");
		reg.pc = reg.stack.pop();
	}

	

}
