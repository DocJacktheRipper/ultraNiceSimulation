package microController;

public class CommandList implements Sim
{
	public CommandList()
	{

	}
	public void MOVWF(int currentC) {
		System.out.println("MOVLW" + register.wReg);
	}
	
	

	public void MOVLW(int currentC)
	{
		currentC = currentC & 0xFF;
		register.wReg = currentC;
		System.out.println("MOVLW" + register.wReg);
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
		// TODO Auto-generated method stub

	}

	public void CLRF(int currentC)
	{
		// TODO Auto-generated method stub

	}

	public void CLRW()
	{
		// TODO Auto-generated method stub

	}

}
