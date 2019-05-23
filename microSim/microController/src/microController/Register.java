package microController;

import stack.ArrayStack;

public class Register{

	public int wReg = 0;
	
//	public int[] stack = new int[8];
//	public static int stackPointer = 0;
	public ArrayStack stack = new ArrayStack();
	
	public int[] fReg = new int[256];
	
	
	StatusRegister status = new StatusRegister();
	
	
	void countTMR0() {
		fReg[1]++;
		if(fReg[1] == 256) {
			GUI.breakpoints.getCellData(Sim.zeilen[Sim.reg.pc+1]).setSelected(true);
			fReg[1]=0;
		}
	}
	
	
	public int pc;
	
}
