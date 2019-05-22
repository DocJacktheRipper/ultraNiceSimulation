package microController.gui_content;

public class StackTable {

	private int pos;
	private int wert;
	
	public StackTable(int a, int b) {
		this.pos = a;
		this.wert = b;
		}
	
	public int getPos() {
		return pos;
	}
	
	public int getWert() {
		return wert;
	}
	
	public void setPos(int p) {
		this.pos = p;
	}
	
	public void setWert(int w) {
		this.wert = w;
	}
}
