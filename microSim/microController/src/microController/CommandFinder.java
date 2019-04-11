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
			System.out.println("Erstes Hex: 	3");
			startWith3(currentC);
			break;
		case 2:
			System.out.println("Erstes Hex:	2");
			startWith2(currentC);
			break;
		case 1:
			System.out.println("Erstes Hex: 	1");
			startWith1(currentC);
			break;
		case 0:
			System.out.println("Erstes Hex: 	0");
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
		currentC = currentC >> 8;
		currentC = currentC & 0x0F;

		if ((currentC & 0xE) == 0xE) {
			alleBefehle.ADDLW(currentC);
			return;
		}
		if ((currentC & 0xC) == 0xC) {
			alleBefehle.SUBLW(currentC);
			return;
		}
		alleBefehle.MOVLW(currentC);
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
		switch (currentC >> 8) {
		// Bitoriented Operations
		case 0x14:
			alleBefehle.BSF(currentC);
			break;
		case 0x10:
			alleBefehle.BCF(currentC);
			break;
		case 0x18:
			alleBefehle.BTFSC(currentC);
			break;
		case 0x1C:
			alleBefehle.BTFSS(currentC);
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
		case 0x8:
			alleBefehle.MOVF(currentC);
			break;
		case 0x7:
			alleBefehle.ADDWF(currentC);
			break;
		case 0x2:
			alleBefehle.SUBWF(currentC);
			break;

		case 0xB:
			alleBefehle.DECFSZ(currentC);
			break;
		case 0xF:
			alleBefehle.INCFSZ(currentC);
			break;
		case 0xD:
			alleBefehle.RLF(currentC);
			break;
		case 0xC:
			alleBefehle.RRF(currentC);
			break;

		// Clear
		case 0x01:
			if (currentC <= 0x7F) {
				alleBefehle.CLRF(currentC);
			} else if (currentC > 0x7F) {
				alleBefehle.CLRW();
			}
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
			System.out.println("RETURN");
			return;
		}
		System.out.println("NOP");
	}

	// public void firstTry(int i)
	// {
	// int currentC = programmBefehle[i];
	// // Bitmaske der ersten "6" Bits (9.-14. Stelle)
	// int first2Hexes = (currentC >> 8);
	// System.out.println(first2Hexes);
	//
	// switch (first2Hexes) {
	// // Literal & Control Operations
	// case 0x30:
	// case 0x31:
	// case 0x32:
	// case 0x33:
	// alleBefehle.MOVLW(currentC);
	// break;
	// case 0x3E:
	// alleBefehle.ADDLW(currentC);
	// break;
	// case 0x3C:
	// alleBefehle.SUBLW(currentC);
	// break;
	//
	// case 0x20:
	// alleBefehle.CALL(currentC);
	// break;
	// case 0x28:
	// alleBefehle.GOTO(currentC);
	// break;
	//
	// // Byteoriented Operations
	// case 0x0:
	// zeroStartCommands(currentC); // U.A. MOVWF & SLEEP
	// break;
	// case 0x8:
	// alleBefehle.MOVF(currentC);
	// case 0x7:
	// alleBefehle.ADDWF(currentC);
	// case 0x2:
	// alleBefehle.SUBWF(currentC);
	//
	// case 0xB:
	// alleBefehle.DECFSZ(currentC);
	// case 0xF:
	// alleBefehle.INCFSZ(currentC);
	// case 0xD:
	// alleBefehle.RLF(currentC);
	// case 0xC:
	// alleBefehle.RRF(currentC);
	//
	// // Bitoriented Operations
	// case 0x14:
	// alleBefehle.BSF(currentC);
	// case 0x10:
	// alleBefehle.BCF(currentC);
	// case 0x18:
	// alleBefehle.BTFSC(currentC);
	// case 0x1C:
	// alleBefehle.BTFSS(currentC);
	//
	// case 0x01:
	// if (currentC == 0xFF) {
	// alleBefehle.CLRF(currentC);
	// } else if (currentC == 0x7F) {
	// alleBefehle.CLRW();
	// } else
	// System.out.println("Fehler");
	// default:
	// System.out.println("Befehl nicht implementiert!");
	// }
	// }

}