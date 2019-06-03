package microController;

public class SystemTimer {

	public long starttime;
	public long endtime;
	public long systemtime;
	
	public SystemTimer() {
		
	}
	
	public void calcTime() {
		this.systemtime = this.endtime - this.starttime;
	}
}
