package microController;

public class CommandFinder implements Sim
{
	CommandList alleBefehle = new CommandList();

	int[] programmBefehle;

	public CommandFinder()
	{
		this.programmBefehle = Sim.programmBefehle;
	}

	/**
	 * Figures out which command to do.
	 * 
	 * @param position of command in stack of program commands.
	 */
	public void befehlsaufruf(int i)
	{
		
		first2Bits(i);
		reg.pc++;
	}

	/**
	 * Splits Commands in 4 directions for better orientation.
	 * @param i
	 */
	private void first2Bits(int i)
	{
		int currentC = programmBefehle[i];

		switch (currentC >> 12) {
		case 3:
			//System.out.println("Erstes Hex: 	3");
			startWith3(currentC);
			break;
		case 2:
			//System.out.println("Erstes Hex:	2");
			startWith2(currentC);
			break;
		case 1:
			//System.out.println("Erstes Hex: 	1");
			startWith1(currentC);
			break;
		case 0:
			//System.out.println("Erstes Hex: 	0");
			startWith0(currentC);
			break;

		default:
			System.out.println("Fehlerhafter Befehlscode");
		}
	}

	/**
	 * Standard arithmetic
	 * 
	 * @param currentC
	 */
	private void startWith3(int currentC)
	{
		int temp = currentC >> 8;
		temp = temp & 0x0F;

		if ((temp & 0xE) == 0xE) {
			alleBefehle.ADDLW(currentC);
			return;
		}
		if ((temp & 0xC) == 0xC) {
			alleBefehle.SUBLW(currentC);
			return;
		}
		if ((temp & 0xC) == 0x0) {
			alleBefehle.MOVLW(currentC);
			return;
		}
		if ((temp & 0xF) == 0x9) {
			alleBefehle.ANDLW(currentC);
			return;
		}
		if ((temp & 0xF) == 0x8) {
			alleBefehle.IORLW(currentC);
			return;
		}
		if ((temp & 0xF) == 0xA) {
			alleBefehle.XORLW(currentC);
			return;
		}
		if ((temp & 0xC) == 0x4) {
			alleBefehle.RETLW(currentC);
			return;
		}
		System.out.println("Noch nicht implementiert.");
	}

	/**
	 * CALL or GOTO
	 * 
	 * @param currentC
	 */
	private void startWith2(int currentC)
	{
		if ((currentC & 0x800) == 0x0) {
			alleBefehle.CALL(currentC);
		} else if ((currentC & 0x800) == 0x800) {
			alleBefehle.GOTO(currentC);
		} else
			System.out.println("Command not found.");
	}

	/**
	 * Bitoriented Operations
	 * 
	 * @param currentC
	 */
	private void startWith1(int currentC)
	{
		switch ((currentC >> 10) & 3) {
		// Bitoriented Operations
		case 0x0:
			alleBefehle.BCF(currentC);
			break;
		case 0x1:
			alleBefehle.BSF(currentC);
			break;
		case 0x2:
			alleBefehle.BTFSS(currentC);
			break;
		case 0x3:
			alleBefehle.BTFSC(currentC);
			break;
		}
	}

	/**
	 * Byteoriented Operations
	 * 
	 * @param currentC
	 */
	private void startWith0(int currentC)
	{
		// Byteoriented Operations
		switch (currentC >> 8) {
		case 0x0:
			zeroStartCommands(currentC); // U.A. MOVWF & SLEEP
			break;
		// Clear
		case 0x01:
			if (currentC <= 0x7F) {
				alleBefehle.CLRW();
				break;
			} else if (currentC > 0x7F) {
				alleBefehle.CLRF(currentC);
				break;
			}
		case 0x2:
			alleBefehle.SUBWF(currentC);
			break;
		case 0x3:
			alleBefehle.DECF(currentC);
			break;
		case 0x4:
			alleBefehle.IORWF(currentC);
			break;
		case 0x5:
			alleBefehle.ANDWF(currentC);
			break;
		case 0x6:
			alleBefehle.XORWF(currentC);
			break;
		case 0x7:
			alleBefehle.ADDWF(currentC);
			break;
		case 0x8:
			alleBefehle.MOVF(currentC);
			break;
		case 0x9:
			alleBefehle.COMF(currentC);
			break;
		case 0xA: 
			alleBefehle.INCF(currentC);
			break;
		case 0xB:
			alleBefehle.DECFSZ(currentC);
			break;
		case 0xC:
			alleBefehle.RRF(currentC);
			break;
		case 0xD:
			alleBefehle.RLF(currentC);
			break;
		case 0xE:
			System.out.println("Swap nibbles in f");
			break;
		case 0xF:
			alleBefehle.INCFSZ(currentC);
			break;
		}

	}

	private void zeroStartCommands(int currentC)
	{
		if ((currentC & 0x80) == 0x80) {
			alleBefehle.MOVWF(currentC);
			return;
		}
		if ((currentC & 0x63) == 0x63) {
			alleBefehle.SLEEP();
			return;
		}
		if( (currentC & 0x64) == 0x64) {
			System.out.println("CLRWDT");
			return;
		}
		if( (currentC & 0x9) == 0x9) {
			System.out.println("RETFIE");
			return;
		}
		if( (currentC & 0x8) == 0x8) {
			alleBefehle.RETURN();
			return;
		}
		System.out.println("NOP");
	}
}