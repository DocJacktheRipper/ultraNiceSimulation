package microController;

class Watchdog {
	private int counter;
	
	Watchdog(){
		counter = 0;
	}
	
	/**
	 * Increments Watchdog-Counter. When reached certain point, throws error-message
	 */
	void count() {
		counter++;
		if(counter >= 100000) {
			System.out.println("ERROR: Deadlock occoured.\n"
					+ "Please terminate Program.");
			// TODO reset!!!
		}
	}
	/**
	 * Set Watchdog-Counter to 0.
	 */
	void reset() {
		counter = 0;
	}
}
