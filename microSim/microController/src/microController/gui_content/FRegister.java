package microController.gui_content;

public class FRegister {
	
	private int adr1;
	private int adr2;
	private int wert1;
	private int wert2;
	
	private String str1;
	private String str2;
	private String str3;
	private String str4;
	
	public FRegister(int adr1, int wert1, int adr2, int wert2) {
		this.adr1 = adr1;
		this.adr2 = adr2;
		this.wert1 = wert1;
		this.wert2 = wert2;
	}
	
	public FRegister(String hexString, String hexString2, String hexString3, String hexString4) {
		this.str1 = hexString;
		this.str2 = hexString2;
		this.str3 = hexString3;
		this.str4 = hexString4;
	}

	public int getAdr1() {
		return adr1;
	}
	public int getAdr2() {
		return adr2;
	}
	public int getWert1() {
		return wert1;
	}
	public int getWert2() {
		return wert2;
	}
	
	public void setAdr1(int a) {
		this.adr1 = a;
	}
	public void setAdr2(int a) {
		this.adr1 = a;
	}
	public void setWert1(int a) {
		this.adr1 = a;
	}
	public void setWert2(int a) {
		this.adr1 = a;
	}
	
	//-------------- Hexa-String ---------------//
	public String getStr1() {
		return str1;
	}
	public String getStr2() {
		return str2;
	}
	public String getStr3() {
		return str3;
	}
	public String getStr4() {
		return str4;
	}
	
	public void setStr1(String a) {
		this.str1 = a;
	}
	public void setStr2(String a) {
		this.str2 = a;
	}
	public void setStr3(String a) {
		this.str3 = a;
	}
	public void setStr4(String a) {
		this.str4 = a;
	}
}
