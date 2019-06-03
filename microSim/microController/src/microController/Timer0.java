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
				System.out.println("TM0 ausgelöst");
				reg.fReg[1]=0;
				
				if(reg.intcon.isEnabledTimer0() && !reg.intcon.isFlag_TOIF()) {
					reg.intcon.setFlag_TOIF();
//					reg.fReg[11] = (reg.fReg[11] & ~(1 << 5));
					reg.intcon.interrupt();
				}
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
