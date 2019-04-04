package microController;

public class CommandFinder implements Sim
{
	CommandList alleBefehle = new CommandList();

	int[] programmBefehle;

	public CommandFinder()
	{
		this.programmBefehle = Sim.programmBefehle;
	}

	public void befehlsaufruf(int i)
	{
		int currentC = programmBefehle[i];
		// Bitmaske der ersten "6" Bits (9.-14. Stelle)
		int first2Hexes = (currentC >> 8);
		System.out.println(first2Hexes);

		switch (first2Hexes) {
		// Literal & Control Operations
		case 0x30:
		case 0x31:
		case 0x32:
		case 0x33:
			alleBefehle.MOVLW(currentC);
			break;
		case 0x3E:
			alleBefehle.ADDLW(currentC);
			break;
		case 0x3C:
			alleBefehle.SUBLW(currentC);
			break;

		case 0x20:
			alleBefehle.CALL(currentC);
			break;
		case 0x28:
			alleBefehle.GOTO(currentC);
			break;

		// Byteoriented Operations
		case 0x0:
			zeroStartCommands(currentC); // U.A. MOVWF & SLEEP
			break;
		case 0x8:
			alleBefehle.MOVF(currentC);
		case 0x7:
			alleBefehle.ADDWF(currentC);
		case 0x2:
			alleBefehle.SUBWF(currentC);

		case 0xB:
			alleBefehle.DECFSZ(currentC);
		case 0xF:
			alleBefehle.INCFSZ(currentC);
		case 0xD:
			alleBefehle.RLF(currentC);
		case 0xC:
			alleBefehle.RRF(currentC);

			// Bitoriented Operations
		case 0x14:
			alleBefehle.BSF(currentC);
		case 0x10:
			alleBefehle.BCF(currentC);
		case 0x18:
			alleBefehle.BTFSC(currentC);
		case 0x1C:
			alleBefehle.BTFSS(currentC);

		case 0x01:
			if (currentC == 0xFF) {
				alleBefehle.CLRF(currentC);
			} else if (currentC == 0x7F) {
				alleBefehle.CLRW();
			} else
				System.out.println("Fehler");
		default:
			System.out.println("Befehl nicht implementiert!");
		}
	}

	private void zeroStartCommands(int currentC)
	{
		System.out.println("Noch nicht entschieden.");

		switch (currentC) {
		case 0x63:
			alleBefehle.SLEEP();
		}
	}

}
