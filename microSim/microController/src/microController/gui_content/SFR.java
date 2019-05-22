package microController.gui_content;

public class SFR {
	
	private String name1;
	private String name2;
	private String wert1;
	private String wert2;
	
	public SFR(String name1, String wert1, String name2, String wert2) {
		this.name1 = name1;
		this.name2 = name2;
		this.wert1 = wert1;
		this.wert2 = wert2; 
	}
	
	public String getName1() {
		return name1;
	}
	public String getName2() {
		return name2;
	}
	public String getWert1() {
		return wert1;
	}
	public String getWert2() {
		return wert2;
	}
	
	public void setName1(String a) {
		this.name1 = a;
	}
	public void setName2(String a) {
		this.name2 = a;
	}
	public void setWert1(String a) {
		this.wert1 = a;
	}
	public void setWert2(String a) {
		this.wert2 = a;
	}
	
	
}
