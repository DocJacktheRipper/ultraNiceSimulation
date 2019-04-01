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
	
	public static int[] programmBefehle =  new int[1024];

	public static void main(String[] args) throws IOException 
	{
//         Einleser leser = new Einleser();
		FileReading fileInput = new FileReading();
		
		CommandFinder parser = new CommandFinder(programmBefehle);
	}
	
	
	


}
