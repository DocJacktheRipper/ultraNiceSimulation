package microController;

import stack.ArrayStack;

public class Register{

	public int wReg = 0;
	
	public ArrayStack stack = new ArrayStack();
	
	public int[] fReg = new int[256];
	
	
	StatusRegister status = new StatusRegister();
	
	INTCON intcon = new INTCON();
	
	Timer0 timer0 = new Timer0();
	Watchdog watchdog = new Watchdog();

	
	//**************** Program Counter ****************//
	public int pc;
	
	public void pcInc() {
		setPC(pc+1);
		setPCL();
	}
	
	public void pcDec() {
		pc--;
		if(pc < 0) {
			pc = 0;
		}
		setPCL();
	}
	
	public void pcReset() {
		pc = 0;
		setPCL();
	}
	
	/**
	 * Return Program Counter, based on pcl in SFR.
	 * @return pc 
	 */
	public int getPC() {
		int p =fReg[2] + (pc & 0x700);
		return p;
	}
	public void setPC(int value) {
		pc = value & (fReg[0xa]<<8 | 0xFF);
		setPCL();
	}
	private void setPCL() {
		fReg[2] = pc & 0xFF;
		fReg[2+0x80] = pc & 0xFF;
}
}
