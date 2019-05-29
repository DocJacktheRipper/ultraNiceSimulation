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

	
//	public int pc;
	
	public void pcInc() {
		fReg[2]++;
		fReg[2+0x80]++;
		if(fReg[2] > 0xFF) {
			fReg[0xa]++;
			fReg[0x8a]++;
			
			fReg[2] = 0;
			fReg[0x82] = 0;
		}
	}
	
	public void pcDec() {
		fReg[2]--;
		fReg[2+0x80]--;
		if(fReg[2] < 0) {
			if(fReg[0xa] > 0) {
				fReg[0xa]--;
				fReg[0x8a]--;
			}
			fReg[2] = 0xFF;
			fReg[0x82] = 0xFF;
		}
	}
	
	public void pcReset() {
		fReg[2] = 0;
		fReg[2+0x80] = 0;
		fReg[0xa] = 0;
		fReg[0x8a] = 0;
	}
	
	public int getPC() {
		return fReg[2] + (fReg[0xa] << 8);
	}
	public void setPC(int value) {
		fReg[2] = value & 0xFF;
		fReg[2+0x80] = value & 0xFF;
		fReg[0xa] = value >> 8;
		fReg[0x8a] = value >> 8;
	}
}
