package microController;

public class CommandList implements Sim
{
	public CommandList()
	{

	}

	private int indirect(int currentC) {
		return reg.fReg[4];
	}
	private void destiny(int currentC, int wert) {
		currentC = currentC & 0xFF;
		if((currentC >> 7)==0) {
			reg.wReg = wert;
		}
		else {
			if(currentC == 0) {
				currentC = indirect(currentC);
			}
			reg.fReg[currentC] = wert;
		}
	}
	private void setZ() {
		reg.fReg[0x03] = reg.fReg[0x03] | 0b100;
	}

	
	public void MOVWF(int currentC) {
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
		
		int wert = reg.wReg + currentC;
		if (reg.wReg > 255) {
			// Set bit 0(Carry) of status-reg to "1" to signal an overflow
			reg.fReg[0x03] = reg.fReg[0x03] | 0b1;
			wert = wert - 0xFF;
		}
		if(wert == 0) {
			setZ();
		}
		reg.wReg = wert;
		System.out.println("ADDLW " + reg.wReg);
	}

	public void SUBLW(int currentC)
	{
		currentC = currentC & 0xFF;
		currentC = ~ currentC;
		currentC++;
		
		ADDLW(currentC);
		System.out.println("SUBLW" + reg.wReg);
	}
	public void ADDWF(int currentC)
	{
		currentC = currentC & 0xFF;
		int wert = reg.wReg + reg.fReg[currentC];
		
		if (reg.wReg > 255) {
			// Set bit 0(Carry) of status-reg to "1" to signal an overflow
			reg.fReg[0x03] = reg.fReg[0x03] | 0b1;
			wert = wert - 0xFF;
		}
		if(wert == 0) {
			setZ();
		}
		
		destiny(currentC, wert);
//		if((currentC >> 7)==0) {
//			reg.wReg = wert;
//		}
//		else {
//			if(currentC == 0) {
//				currentC = indirect(currentC);
//			}
//			reg.fReg[currentC] = wert;
//		}
		System.out.println("ADDWF");
	}

	public void SUBWF(int currentC)
	{
		currentC = currentC & 0xFF;
		int alu = reg.fReg[currentC];
		alu = (~alu)+1;
		
		int wert = reg.wReg + alu;
		
		destiny(currentC, wert);
		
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
		System.out.println("DECFSZ");
		int wert = reg.fReg[currentC];
		if(wert != 0) {
			wert--;
			destiny(currentC, wert);
		}
	} //TODO
	public void DECF(int currentC) {
		System.out.println("DECF");
		int wert = reg.fReg[currentC]-1;
		destiny(currentC, wert);
	}

	public void INCFSZ(int currentC)
	{
		System.out.println("INCFSZ");
		int wert = reg.fReg[currentC];
		if(wert != 0) {
			wert++;
			destiny(currentC, wert);
		} else
			reg.pc++;
	}
	//TODO
	public void INCF(int currentC) {
		System.out.println("DECFSZ");
		int wert = reg.fReg[currentC];
		wert++;
		destiny(currentC, wert);
		
	}

	public void RLF(int currentC)
	{
		System.out.println("RLF");
	}
	public void RRF(int currentC)
	{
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
		System.out.println("CLRF");
	}
	public void CLRW()
	{
		System.out.println("CLRW");
	}

	
	public void IORLW(int currentC) {
		System.out.println("IORLW");
	}
	public void XORLW(int currentC) {
		System.out.println("XORLW");
	}
	public void ANDLW(int currentC) {
		System.out.println("ANDLW");
	}
	

	public void RETLW(int currentC) {
		System.out.println("RETLW");
	}
	public void RETURN() {
		System.out.println("RETURN");
		reg.pc = reg.stack.pop();
	}

	

}
