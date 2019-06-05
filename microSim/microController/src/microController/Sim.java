package microController;

public interface Sim
{
	/** Befehlsspeicher - sprich Speicher für Programmbefehle. 
	 * Sollte möglicherweise als Stack umgesetzt werden(?)
	 * Zeiger = pc
	 */
	public static int[] programmBefehle = new int[1024];
	
	public static int[] datenSpeicher = new int[128];
	
	public static int[] zeilen = new int [1024]; 
	
	Register reg = new Register();
	
	CommandFinder decoder = new CommandFinder();
	CommandList alleBefehle = new CommandList();
	
	SystemTimer syTime = new SystemTimer();
}
