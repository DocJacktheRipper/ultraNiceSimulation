 package microController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Einleser implements Sim
{
	public int maxBefehle = 0;

	public Einleser() {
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

		BufferedReader buffer = new BufferedReader(new FileReader(path));
		String line;
		
		while ((line = buffer.readLine()) != null) {
			if (line.substring(0, 1).equals("0")) {
				maxBefehle++;
			}
		}
		
		int i=0;
		while ((line = buffer.readLine()) != null) {
			if (line.substring(0, 1).equals("0")) {

				String befehl = line.substring(5, 9);
				
				programmBefehle[i] = Integer.parseInt(befehl, 16);

				// System.out.println(line);
//				System.out.println(programmBefehle[maxBefehle]);
				i++;
			}
		}
		System.out.println("Länge: " + programmBefehle.length);
		System.out.println(maxBefehle);
		buffer.close();

	}
}