package microController;

public interface Sim
{
	public static int[] programmBefehle = new int[1024];
	
	public static int[] datenSpeicher = new int[128];
	
	
	

	
	

	

	
	
	Register register = new Register();
	
	CommandFinder decoder = new CommandFinder();
}
