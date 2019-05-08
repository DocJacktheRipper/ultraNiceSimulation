package microController;

public interface Sim
{
	public static int[] programmBefehle = new int[1024];
	
	public static int[] datenSpeicher = new int[128];
	
	
	public static int[] zeilen = new int [100]; 

	
	

	

	
	
	Register reg = new Register();
	
	CommandFinder decoder = new CommandFinder();
}
