package microController;

class Watchdog extends Thread implements Sim {
	private int counter = 0;
	private int prescaler = 1;
	int time = 18000;
	public boolean enabled = true;
	
	Watchdog(){
		counter = 0;
	}
	
	void setPrescaler() {
		if ((reg.fReg[0x81]&0x8) == 0x8) {
			prescaler = 1 << (reg.fReg[0x81] & 7);
		} else
			prescaler = 1;
	}
	
	/**
	 * Increments Watchdog-Counter. When reached certain point, throws error-message
	 */
	void count() {
		if(enabled) {
		counter++;
		if (counter%prescaler == 0) {
			time--;
			if(time < 0) {
				System.out.println("ERROR: Deadlock occoured.\n"
						+ "Please terminate Program.");
				reset();
			}
		}
		}
	}
	/**
	 * Set Watchdog-Counter to 0. And reset Register.
	 */
	void reset() {
		time = 18000;
		counter = 0;
		
		// Status 
		reg.fReg[3] = reg.fReg[3] & 0x1F;
		reg.fReg[0x83] = reg.fReg[3] & 0x1F;
		reg.status.set_PD(1);
		reg.status.set_TO(0);
		
		// Der Rest
	    reg.fReg[1] = 0;
		reg.fReg[0xB] = 0;
		reg.fReg[5+0x80] = 0x1F;
		reg.fReg[6+0x80] = 0xFF;
		reg.fReg[1+0x80] = 0xFF;

		
		reg.pcReset();
	}
	
	public void resetWD() {
		time = 18000;
	}
	
	public void SLEEPcount() 
	{
		resetWD();
		setPrescaler();
		reg.status.set_PD(0);
		
		while (true) {
			
			counter++;
			if (counter%prescaler == 0) {
				time--;
//				try {
//					Thread.sleep(1);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
				if(time < 0) {
					System.out.println("Interrupt from Sleep");
					SLEEPreset();
					break;
				}
			}
			
		}
	}

	private void SLEEPreset() {
		time = 18000;
		counter = 0;
		// TODO
		// Status 
		int temp = alleBefehle.acc.getValue(3);
		temp = temp & 7;
		reg.fReg[3] = temp;
		reg.fReg[0x83] = temp;
		reg.status.set_PD(0);
		reg.status.set_TO(1);
		
		// Der Rest
	    reg.fReg[1] = 0;
		reg.fReg[0xB] = 0;
		reg.fReg[5+0x80] = 0x1F;
		reg.fReg[6+0x80] = 0xFF;
		reg.fReg[1+0x80] = 0xFF;
		
	}
	
}
