/**
 * 
 */
package microController;

/**
 * @author Jack
 *
 */
public class Databank implements Sim
{
	// Hier speichern?
	int[] fRegister;
	/**
	 * The F-Register
	 */
	public Databank() {
		fRegister = new int[256];
	}
	
	/**
	 * @param direction 
	 * @return index for register 'f'
	 */
	int getDirection(int direction) {
		if((direction & 0x7F)==0)
			return indirect();
		return (direction & 0x7F) | getBank();
	}
	
	int getBank() {
		return (reg.fReg[3] & 0b100)>>2;
	}
	
	/** If direction is 0, get back direction saved by indirect.**/
	int indirect() {
		return reg.fReg[4];
	}

}
