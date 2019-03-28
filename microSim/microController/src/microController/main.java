package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.filechooser.FileNameExtensionFilter;

public class main {
	
	public static int[] befehle =  new int[1024];

	public static void main(String[] args) throws IOException 
	{
         Einleser leser = new Einleser();
         leser.werte();

		
	}
	
	private void befehlsaufruf(int i) {
		int zwSpeicher = befehle[i] >> 8;
		int erste2Bits = zwSpeicher & 0b11;
		erste2Bits = erste2Bits << 8;
		switch (erste2Bits) {
		case 0b00: zeroStartCommand(i);
		case 0b10: ; //TODO!!!!!!!!!!!!!!!
		}
		
	}

	private void zeroStartCommand(int i) {
		int zwSpeicher = befehle[i] >> 6;
		int zweite2Bits = zwSpeicher & 0b11;
		zweite2Bits = zweite2Bits << 6;
		switch (zweite2Bits) {
		
		}
		
	}

	private void movLW() {
		
	}
	
	private void addLW() {
		
	}
	
	private void subLW() {
		
	}
	
	private void addWF() {
		// TODO Auto-generated method stub
		
	}
	

	
	
	


}
