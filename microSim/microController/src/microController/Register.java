package microController;

public class Register{

	public int wReg = 0;
	
	public static int[] stack = new int[8];
	
	public static int stackPointer = 0;
	
	public static int[] fReg = new int[256];
	
	public int pc;
}
