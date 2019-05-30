package microController;

import javafx.application.Platform;

public class CPU extends Thread{
	
    Thread t;



	public void run()  {

    	System.out.println("hallo");
				if (GUI.breakpoints.getCellData(Sim.zeilen[Sim.reg.getPC()]).isSelected()) {
					Sim.decoder.befehlsaufruf(Sim.reg.getPC());
				}
				while (!Sim.reg.intcon.isFlagINT()&&!Sim.reg.intcon.isFlagRB()&&!Sim.reg.intcon.isFlagTimer0()&&!GUI.breakpoints.getCellData(Sim.zeilen[Sim.reg.getPC()]).isSelected()) {


					Sim.decoder.befehlsaufruf(Sim.reg.getPC());
					
					//GUI.lst.requestFocus();
//					lst.getSelectionModel().select(zeilen[reg.getPC()]);


				}
				
		        Platform.runLater(new Runnable() {
		              @Override
		              public void run() {
		            	  GUI.setBreakPoint();
		            	  GUI.refreshReg();
		            	  GUI.lst.requestFocus();
						GUI.lst.getSelectionModel().select(Sim.zeilen[Sim.reg.getPC()]);
						GUI.run.setDisable(false);
						GUI.stop.setDisable(true);
		              }
		        }); 


    }

}
