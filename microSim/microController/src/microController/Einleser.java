package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Einleser {
	
	
	public Einleser() {
		
	}


	public void komplett() throws IOException {
	    
		BufferedReader buffer = new BufferedReader(
				new FileReader("C:/Users/Benjamin/Desktop/GIT/MeinGit/microSim/assemblerProgramme/TPicSim1.LST"));
		
		String line;
		while ((line = buffer.readLine()) != null) {
			System.out.println(line);
		}
		werte(buffer);
		buffer.close();
		
	}
	
	
	public void werte(BufferedReader buffer) throws IOException {
		String line;
		int i = 0;
		while ((line = buffer.readLine()) != null) {
			if(line.substring(0, 1).equals("0")) {
				
				String befehl = line.substring(5, 9);
				main.programmBefehle[i] = Integer.parseInt(befehl, 16);
	
//				System.out.println(line);
//				System.out.println(Befehle[i]);
				i++;
			}
		}
		buffer.close();
		
	}
	
	
	
	
	
//	public void lesen() throws IOException {
//	String filePath = "C:/Users/Benjamin/Desktop/GIT/MeinGit/microSim/assemblerProgramme/TPicSim1.LST";
//	File file = new File(filePath);
//
//
//		FileInputStream inputStream = new FileInputStream(file);
//		InputStreamReader inputStreamReader = new InputStreamReader(inputStream);			
//		BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
//		StringBuilder stringBuilder = new StringBuilder();
//
//
//		stringBuilder.append(bufferedReader.readLine());
//		while(bufferedReader.ready())
//		{
//			
//			
//			stringBuilder.append("\r\n");
//	
//				stringBuilder.append(bufferedReader.readLine());	
//			
//			
//						
//		}
		// Print the content of the file on the screen
//		System.out.println(stringBuilder.toString());
//		String zeilenText =  stringBuilder.toString();
//}
}