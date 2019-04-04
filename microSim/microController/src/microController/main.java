package microController;

import java.io.IOException;

public class main {
	
	public static int[] programmBefehle = new int[1024];

	public static void main(String[] args) throws IOException 
	{
//         Einleser leser = new Einleser();
		FileReading fileInput = new FileReading();
		
		CommandFinder parser = new CommandFinder(programmBefehle);
	}
	
	
	


}
