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
					   Sim.syTime.endtime = System.currentTimeMillis();
					   
				        Platform.runLater(new Runnable() {
				              @Override
				              public void run() {
				            	 
				            	Sim.syTime.calcTime();
				            	GUI.refreshReg();
				            	GUI.lst.requestFocus();
								GUI.lst.getSelectionModel().select(Sim.zeilen[Sim.reg.getPC()]);
								GUI.run.setDisable(true);
								GUI.stop.setDisable(false);
				              }
				        }); 
				        
				        try {
							Thread.sleep(10);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

				}
				GUI.stop.setDisable(true);
				GUI.run.setDisable(false);
				 GUI.setBreakPoint();
				GUI.interruptSignal = false;

				


				

				

    }

}
