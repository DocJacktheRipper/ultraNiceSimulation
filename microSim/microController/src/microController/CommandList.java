package microController;

public class CommandList implements Sim
{
	public CommandList()
	{

	}
	public void MOVWF(int currentC) {
		System.out.println("MOVWF");
	}
	
	

	public void MOVLW(int currentC)
	{
		currentC = currentC & 0xFF;
		register.wReg = currentC;
		System.out.println("MOVLW");
	}

	public void ADDLW(int currentC)
	{
		currentC = currentC & 0xFF;
		register.wReg = register.wReg + currentC;
		System.out.println("ADDLW" + register.wReg);
	}

	public void SUBLW(int currentC)
	{
		
		
		currentC = currentC & 0xFF;
		currentC = ~ currentC;
		
		
		register.wReg = register.wReg + currentC;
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
		System.out.println("MOVF");
	}

	public void ADDWF(int currentC)
	{
		System.out.println("ADDWF");
	}

	public void SUBWF(int currentC)
	{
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

}
