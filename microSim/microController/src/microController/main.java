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
		switch (befehle[i]) {
		case 0x111:	addWF();
		
		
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
