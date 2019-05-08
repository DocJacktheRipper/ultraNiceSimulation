package microController;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.RadioButton;



public class LstLine{

	private String text;
	private RadioButton check;
	
	public LstLine (String text, RadioButton check) {
		this.text = text;
		this.check = check;
	}
	
	public String getLine(){
		return text;
	}
	
	public RadioButton getCheck() {
		return check;
	}
	
	public void setLine(String line) {
		this.text = line;
	}
	
	public void setCheck(RadioButton check) {
		
	}
}
