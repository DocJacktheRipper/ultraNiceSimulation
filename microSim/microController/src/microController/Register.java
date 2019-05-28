package microController;

import stack.ArrayStack;

public class Register{

	public int wReg = 0;
	
//	public int[] stack = new int[8];
//	public static int stackPointer = 0;
	public ArrayStack stack = new ArrayStack();
	
	public int[] fReg = new int[256];
	
	
	StatusRegister status = new StatusRegister();
	
	Timer0 timer0 = new Timer0();
	Watchdog watchdog = new Watchdog();
	
	public int pc;
	
}
