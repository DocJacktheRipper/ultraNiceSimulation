package microController;

public class CommandList implements Sim
{
	public CommandList()
	{

	}

	private int indirect(int currentC) {
		return register.fReg[4];
	}

	
	public void MOVWF(int currentC) {
		System.out.println("MOVWF");
	}
	
	

	public void MOVLW(int currentC)
	{
		currentC = currentC & 0xFF;
		register.wReg = currentC;
		System.out.println("MOVLW " + register.wReg);
	}

	public void ADDLW(int currentC)
	{
		currentC = currentC & 0xFF;
		register.wReg = register.wReg + currentC;
		if (register.wReg >= 255) {
			// Set bit 0 of status-register to one to signal an overflow
		}
		System.out.println("ADDLW " + register.wReg);
	}

	public void SUBLW(int currentC)
	{
		currentC = currentC & 0xFF;
		currentC = ~ currentC;
		currentC++;
		
		ADDLW(currentC);
		System.out.println("SUBLW" + register.wReg);
	}

	public void CALL(int currentC)
	{
		System.out.println("CALL");
	}

	public void GOTO(int currentC)
	{
		System.out.println("GOTO");
	}

	public void MOVF(int currentC)
	{
		currentC = currentC & 0xFF;
		
		if((currentC & 0x880) == 0x880) {
			
		}
		
		System.out.println("MOVF");
	}

	public void ADDWF(int currentC)
	{
		currentC = currentC & 0xFF;
		int wert = register.wReg + register.fReg[currentC];
		
		
		if((currentC >> 7)==0) {
			register.wReg = wert;
		}
		else {
			if(currentC == 0) {
				currentC = indirect(currentC);
			}
			register.fReg[currentC] = wert;
		}
		System.out.println("ADDWF");
	}

	

	public void SUBWF(int currentC)
	{
		currentC = currentC & 0xFF;
		int alu = register.fReg[currentC];
		alu = (~alu)+1;
		
		int wert = register.wReg + alu;
		
		if((currentC >> 7)==0) {
			register.wReg = wert;
		}
		else {
			register.fReg[currentC] = wert;
		}
		
		
		System.out.println("SUBWF");
	}

	public void DECFSZ(int currentC)
	{
		System.out.println("DECFSZ");
	}

	public void INCFSZ(int currentC)
	{
		System.out.println("INCFSZ");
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

}
