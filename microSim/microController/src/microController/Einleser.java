package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Einleser implements Sim {
	
	public int maxBefehle = 0;
	
	public Einleser() {
		
	}
	
	public String text(BufferedReader buffIn) throws IOException {
	    StringBuilder everything = new StringBuilder();
	    String line;
	    
	    
	    while( (line = buffIn.readLine()) != null) {
	       everything.append("\r\n");
	       everything.append(line);
	       
	       if(line.substring(0, 1).equals("0")) {
				
				String befehl = line.substring(5, 9);
				programmBefehle[maxBefehle] = Integer.parseInt(befehl, 16);
	
				System.out.println(programmBefehle[maxBefehle]);
				maxBefehle++;
			}
	    }
	    return everything.toString();
	} //geklaut!!


	public void komplett() throws IOException {
		BufferedReader buffer = new BufferedReader(new FileReader("microSim/assemblerProgramme/TPicSim1.LST"));
		
		String line;
		while ((line = buffer.readLine()) != null) {
			System.out.println(line);
		}
		buffer.close();
		
	}
	
	
	public void werte(String path) throws IOException {
		
		BufferedReader buffer = new BufferedReader(new FileReader(path));
		String line;
		int i = 0;
		while ((line = buffer.readLine()) != null) {
			if(line.substring(0, 1).equals("0")) {
				
				String befehl = line.substring(5, 9);
				programmBefehle[i] = Integer.parseInt(befehl, 16);
	
//				System.out.println(line);
				System.out.println(programmBefehle[i]);
				i++;
			}
		}
		System.out.println("Länge: " + programmBefehle.length);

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
//}
}

