package microController;

public class CommandFinder {
	commandList alleBefehle = new commandList();
	int[] programmBefehle;

	public CommandFinder(int[] programmBefehle) {
		this.programmBefehle = programmBefehle;
	}
	
	private void befehlsaufruf(int i) {
		int command = programmBefehle[i];
		
		if( (command & 0xF0) == 0x00) {
			noOperands(command);
		}
		
//		int zwSpeicher = programmBefehle[i] >> 8;
//		int erste2Bits = zwSpeicher & 0b11;
//		erste2Bits = erste2Bits << 8;
//		switch (erste2Bits) {
//		case 0b00: zeroStartCommand(i);
//		case 0b10 | 0b11 : ; //TODO!!!!!!!!!!!!!!!
//		}
		
	}

	private void noOperands(int command) {
		switch(command) {
		case 0b1100100: alleBefehle.CLRWDT();
		case 0x63: alleBefehle.SLEEP();
		}
	}

	private void zeroStartCommand(int i) {
		int zwSpeicher = programmBefehle[i] >> 6;
		int zweite2Bits = zwSpeicher & 0b11;
		zweite2Bits = zweite2Bits << 6;
		switch (zweite2Bits) {
		
		}
	}

	
	

	
	
}
