package microController;

class Watchdog extends Thread implements Sim {
	private int counter = 0;
	private int prescaler = 1;
	private int time = 0;
	
	Watchdog(){
		counter = 0;
	}
	
	void setPrescaler() {
		if ((reg.fReg[0x81]&0x8) == 0x8) {
			prescaler = 1;
			prescaler = prescaler << (reg.fReg[0x81]&7);
		} else
			prescaler = 1;
	}
	
	/**
	 * Increments Watchdog-Counter. When reached certain point, throws error-message
	 */
	void count() {
		counter++;
		if (counter%prescaler == 0) {
			time++;
			if(time >= 18) {
				System.out.println("ERROR: Deadlock occoured.\n"
						+ "Please terminate Program.");
				reset();
			}
		}
	}
	/**
	 * Set Watchdog-Counter to 0. And reset Register.
	 */
	void reset() {
		time = 0;
		counter = 0;
		
		// Status 
		int temp = alleBefehle.acc.getValue(3);
		temp = temp & 7;
		reg.status.set_PD(1);
		reg.status.set_TO(1);
		
		// Der Rest
	    reg.fReg[1] = 0;
		reg.fReg[0xB] = 0;
		reg.fReg[5+0x80] = 0x1F;
		reg.fReg[6+0x80] = 0xFF;
		reg.fReg[1+0x80] = 0xFF;
		
		reg.pc = 0;
		
		reg.pc = 0;
	}
	
	public void resetWD() {
		time = 0;
	}
	
	public void SLEEPcount() 
	{
		setPrescaler();
		
		counter++;
		if (counter%prescaler == 0) {
			time++;
			if(time >= 18) {
				System.out.println("ERROR: Deadlock occoured.\n"
						+ "Please terminate Program.");
				SLEEPreset();
			}
		}
	}

	private void SLEEPreset() {
		time = 0;
		counter = 0;
		
		// Status 
		int temp = alleBefehle.acc.getValue(3);
		temp = temp & 7;
		reg.status.set_PD(1);
		reg.status.set_TO(1);
		
		// Der Rest
	    reg.fReg[1] = 0;
		reg.fReg[0xB] = 0;
		reg.fReg[5+0x80] = 0x1F;
		reg.fReg[6+0x80] = 0xFF;
		reg.fReg[1+0x80] = 0xFF;
		
		reg.pc = 0;
	}
	
}
