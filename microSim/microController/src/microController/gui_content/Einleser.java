package microController.gui_content;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import microController.Sim;

public class Einleser implements Sim
{

	public int maxBefehle = 0;

	public Einleser()
	{

	}
	
	public void komplett() throws IOException
	{
		BufferedReader buffer = new BufferedReader(
				new FileReader("microSim/assemblerProgramme/TPicSim1.LST"));

		String line;
		while ((line = buffer.readLine()) != null) {
			System.out.println(line);
		}
		buffer.close();

	}

	public void werte(String path) throws IOException
	{
		maxBefehle = 0;
		BufferedReader buffer = new BufferedReader(new FileReader(path));
		String line;
		int i = 0;
		int j = 0;
		while ((line = buffer.readLine()) != null) {
			
			if (line.substring(0, 1).equals("0")) {

				// Befehle rausfiltern
				String befehl = line.substring(5, 9);
				zeilen[i] = j;
				i++;
				
				// Befehlszähler rausfiltern
				String programmCounter = line.substring(0, 4);
				int cPC = Integer.parseInt(programmCounter, 16);
				
				programmBefehle[cPC] = Integer.parseInt(befehl, 16);

				// System.out.println(line);
//				System.out.println(programmBefehle[maxBefehle]);
				maxBefehle++;
			}
			j++;
		}
		System.out.println("Länge: " + programmBefehle.length);
		System.out.println("Anzahl Befehle:	" + maxBefehle);
		buffer.close();
	}
}
