package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileReader {

	public static void main(String[] args) throws IOException {
		String filePath = "C:/Users/sebas/Documents/HS_Offenburg/Rechnerarchitekturen/microSim/assemblerProgramme/TPicSim1.LST";
		File file = new File(filePath);
		if(file.isFile())
		{
			// Initial setup
			FileInputStream inputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(inputStream);			
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			StringBuilder stringBuilder = new StringBuilder();
 
			// Read everything into a StringBuilder
			stringBuilder.append(bufferedReader.readLine());
			while(bufferedReader.ready())
			{
				stringBuilder.append("\r\n");
				stringBuilder.append(bufferedReader.readLine());				
			}
 
			// Print the content of the file on the screen
			System.out.println(stringBuilder.toString());
			
			String zeilenText =  stringBuilder.toString();
			
		}		
	}
	

}
