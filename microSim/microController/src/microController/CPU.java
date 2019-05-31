package microController;

import javafx.application.Platform;

public class CPU extends Thread{
	
    public Thread iksdee;



	public void run()  {

    	System.out.println("hallo");
//				if (GUI.breakpoints.getCellData(Sim.zeilen[Sim.reg.getPC()]).isSelected()) {
//					Sim.decoder.befehlsaufruf(Sim.reg.getPC());
//				}
				
				
				while (!GUI.interruptSignal && !Sim.reg.intcon.isFlagINT()&&!Sim.reg.intcon.isFlagRB()&&!Sim.reg.intcon.isFlagTimer0()&&!GUI.breakpoints.getCellData(Sim.zeilen[Sim.reg.getPC()]).isSelected()
						&&!Thread.currentThread().isInterrupted()) {


					   Sim.decoder.befehlsaufruf(Sim.reg.getPC());

				}
				GUI.interruptSignal = false;

				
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
