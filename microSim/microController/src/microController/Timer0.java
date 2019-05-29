package microController;

public class Timer0 implements Sim 
{
	private int prescaler = 1;
	private int counter = 0;
	
	Timer0() {
	}
	
	void countTMR0() {
		if (counter % prescaler == 0) {
			reg.fReg[1]++;
			if(reg.fReg[1] >= 256) {
//				reg.pcInc();
				System.out.println("TM0 ausgelöst");
				GUI.breakpoints.getCellData(zeilen[reg.getPC()]).setSelected(true);
				reg.fReg[1]=0;
			}
		}
		counter++;
	}
	
	void setPrescaler() {
		if ((reg.fReg[0x81]&0x8) == 0) {
			prescaler = 2 << (reg.fReg[0x81]&7);
		} else
			prescaler = 1;
	}
}
