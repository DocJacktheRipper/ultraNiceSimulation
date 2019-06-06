package microController;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import microController.gui_content.Einleser;
import microController.gui_content.FRegister;
import microController.gui_content.LstLine;
import microController.gui_content.SFR;
import microController.gui_content.StackTable;

public class GUI extends Application implements Sim
{

	public static Thread cpu = new CPU();
	Einleser leser;
	FileChooser choosing = new FileChooser();

	public static TableView<LstLine> lst = new TableView<LstLine>();
	static TableView<FRegister> regtable = new TableView<FRegister>();
	static TableView<SFR> sfr = new TableView<SFR>();
	static TableView<StackTable> stacktable= new TableView<StackTable>();

	public static Button run = new Button();
	Button step = new Button();
	Button reset = new Button();
	Button filebutton = new Button();
	Button wdogEnable = new Button();
	public static Button stop = new Button();

	
	static Label wreg = new Label("W-reg: ");

	Desktop desktop = Desktop.getDesktop();

	File AssemblerText;
	BufferedReader buffer = null;
	
	boolean initialized = false;
	public static boolean interruptSignal = false;
	

	String string = null;
	int zeile = 0;
	static Label carry = new Label("Carry: ");
	static Label digitCarry = new Label("DC: ");
	static Label Z = new Label("Z: ");
	static Label RP0_bit = new Label("RP0: ");
    
    public static TableColumn<LstLine, RadioButton> breakpoints = new TableColumn<>("BP");
    TableColumn<LstLine, String> lines = new TableColumn<LstLine, String>("LST");
    
    TableColumn<StackTable, Integer> stkPos = new TableColumn<>("Pos");
    TableColumn<StackTable, Integer> stkWert = new TableColumn<>("Adr");
    
    TableColumn<FRegister, String> adr0 = new TableColumn<>("BANK0");
    TableColumn<FRegister, String> gpr0 = new TableColumn<>("GPR");
    TableColumn<FRegister, String> adr1 = new TableColumn<>("BANK1");
    TableColumn<FRegister, String> gpr1 = new TableColumn<>("GPR");
    
    TableColumn<SFR, String> sadr0 = new TableColumn<>("BANK0");
    TableColumn<SFR, String> sfr0 = new TableColumn<>("SFR");
    TableColumn<SFR, String> sadr1 = new TableColumn<>("BANK1");
    TableColumn<SFR, String> sfr1 = new TableColumn<>("SFR");
    
    
    static RadioButton[] toggleA = new RadioButton[5];
    static RadioButton[] toggleB = new RadioButton[8];

    static Label systemTime = new Label("Systemzeit: ");
    static Label wdTime = new Label("Watchdog: ");
    
    
	
//----------------------------------Action---------------------------------------//
	

	@Override
	public void start(Stage primaryStage) throws IOException
	{
//		MCLR();
		
//	    ObservableList<SFR> data = FXCollections.observableArrayList(SFR -> new Observable[] {
//	    	
//	    } );
    
		filebutton.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(final ActionEvent e)
			{
				if (!initialized) {
					firstInitilize();
				}
				
				lst.getItems().clear();
				configureFileChooser(choosing);
				AssemblerText = choosing.showOpenDialog(primaryStage);
				if (AssemblerText != null) {
					buffer = null;
					try {
						buffer = new BufferedReader(new FileReader(AssemblerText));
					} catch (FileNotFoundException e2) {
						e2.printStackTrace();
					}
					try {
						String line;
						while ((line = buffer.readLine()) != null) {
							int nextIndex = lst.getSelectionModel().getSelectedIndex() + 1;
					        lst.getItems().add(nextIndex, new LstLine(line, new RadioButton()));
					        lst.getSelectionModel().select(nextIndex);
						}

						for(int j = 0; j < lst.getItems().size(); j++) {
							if(lines.getCellData(j).substring(0, 1).equals("0")) {
								lst.requestFocus();
								lst.getSelectionModel().select(j);
								lst.scrollTo(j);
								zeile = j;
								break;
							}
						}
						
						for(int j=0xC; j<(0x50+0xC)/2; j++) {
							int k = j + ((0x50-0xC) / 2);
							regtable.getItems().add(new FRegister(Integer.toHexString(j),Integer.toHexString(reg.fReg[j]), Integer.toHexString(k), Integer.toHexString(reg.fReg[k])) );
						}
						
						leser.werte(AssemblerText.toString());
						
						run.setDisable(false);
						step.setDisable(false);
						reset.setDisable(false);
						
						for(int i=0; i<toggleA.length;i++) {
							toggleA[i].setDisable(false);
						}
						for(int i=0; i<toggleB.length;i++) {
							toggleB[i].setDisable(false);
						}
						
					} catch (IOException e1) {
						e1.printStackTrace();
						System.out.println("Datei konnte nicht verarbeitet werden.");
					}
				}

				MCLR();
				refreshReg();
			}
		});

		run.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(final ActionEvent e)
			{

				
//				if(!cpu.isInterrupted()) {
//					cpu.start();
//				}
//				else {
//					Thread.interrupted();
//				}
				cpu = new CPU();


				interruptSignal = false;
				Sim.syTime.starttime = System.currentTimeMillis();
				cpu.start();
				stop.setDisable(false);
				run.setDisable(true);

				
				
				
			}
		});
		wdogEnable.setOnAction(e -> {
			if(reg.watchdog.enabled) {
				reg.watchdog.reset();
				reg.watchdog.enabled = false;
				wdogEnable.setText("Watchdog aktivieren");
			}
			else {
				reg.status.set_PD(0);
				reg.status.set_TO(0);
				reg.watchdog.enabled = true;
				wdogEnable.setText("Watchdog deaktivieren");
				refreshReg();
			}
			
		});
		
		stop.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			synchronized public void handle(final ActionEvent e)
			{	
//                    cpu.interrupt();
//				    cpu.suspend();
				interruptSignal = true;
					stop.setDisable(true);
					run.setDisable(false);

			}
		});

		
		step.setOnAction(new EventHandler<ActionEvent>() {
			@Override 
			public void handle(final ActionEvent e)
			{
				int i = reg.getPC();
				decoder.befehlsaufruf(i);
				refreshReg();
				lst.requestFocus();
				lst.getSelectionModel().select(zeilen[reg.getPC()]);
		    }
		});
		
		reset.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(final ActionEvent e)
			{
				run.setDisable(false);
			    reg.pcReset();
			    reg.wReg = 0;
			    
			    reg.status.set_PD(1);
			    
			    MCLR();
			    refreshReg();
			    
				lst.requestFocus();
				lst.getSelectionModel().select(zeilen[0]);
		    }
		});
		
		sfr0.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<SFR,String>>() {
			@Override
			public void handle(CellEditEvent<SFR, String> t) {

				int p = t.getTablePosition().getRow()+1;
				if(p == 2 || p == 3 || p == 4 || p == 10 || p == 11) {
				    reg.fReg[t.getTablePosition().getRow()+1] = Integer.parseInt(t.getNewValue(),2);
				    reg.fReg[t.getTablePosition().getRow()+1+0x80] = Integer.parseInt(t.getNewValue(),2);
				}
				else {
					reg.fReg[t.getTablePosition().getRow()+1] = Integer.parseInt(t.getNewValue(),2);
				}
				refreshReg();
				System.out.println(reg.fReg[11]);

			}
			
		});
		sfr1.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<SFR,String>>() {
			@Override
			public void handle(CellEditEvent<SFR, String> t) 
			{
				int p = t.getTablePosition().getRow()+1;
				if(p == 2 || p == 3 || p == 4 || p == 10 || p == 11) {
				reg.fReg[t.getTablePosition().getRow()+0x80+1] = Integer.parseInt(t.getNewValue(),2);
			    reg.fReg[t.getTablePosition().getRow()+1] = Integer.parseInt(t.getNewValue(),2);
				}
				else {
					reg.fReg[t.getTablePosition().getRow()+0x80+1] = Integer.parseInt(t.getNewValue(),2);
				}
				refreshReg();
			}
		});
		
		gpr0.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<FRegister,String>>() {

			@Override
			public void handle(CellEditEvent<FRegister, String> t) {

				reg.fReg[t.getTablePosition().getRow()+12] = Integer.parseInt(t.getNewValue(),16);
				
				refreshReg();
			}
			
		});
		gpr1.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<FRegister,String>>() {
			@Override
			public void handle(CellEditEvent<FRegister, String> t) 
			{
				reg.fReg[t.getTablePosition().getRow()+12+(0x2E - 0xC)] = Integer.parseInt(t.getNewValue(),16);

				refreshReg();
			}
		});
		
		
		lst.setOnMouseClicked(null);
		
//-----------------------------Bauen-------------------------------------//		

		
		for(int i=0; i<toggleA.length; i++) {
			toggleA[i] = cheatToggle(toggleA.length - i -1, 5);
			
		}
		for(int i=0; i<toggleB.length; i++) {
			toggleB[i] = cheatToggle(toggleB.length - i -1, 6); 
		}
		
		BorderPane root = new BorderPane();
		HBox unten = new HBox();
		VBox controls = new VBox();
		VBox register = new VBox();
        VBox conandreg = new VBox();
        VBox fregister = new VBox();
        VBox oben = new VBox();
        HBox toggles = new HBox();
        GridPane toggleBoxA = new GridPane();
        GridPane toggleBoxB = new GridPane();

		
		for(int i=0; i<5; i++) {
			toggleBoxA.add(toggleA[i], i+1, 0);
			toggleBoxA.add(new Label(Integer.toString(i)), 5-i, 1);
		}
		for(int i=0; i<8; i++) {
			toggleBoxB.add(toggleB[i], i+1, 0);
			toggleBoxB.add(new Label(Integer.toString(i)), 8-i, 1);
		}
		
		

		toggles.getChildren().addAll(toggleBoxA, toggleBoxB, wdogEnable);
		oben.getChildren().addAll(filebutton, toggles, systemTime, wdTime);
		controls.getChildren().addAll(stop, run, step, reset);
		register.getChildren().addAll(wreg, carry, digitCarry, Z, RP0_bit, stacktable);
		conandreg.getChildren().addAll(controls, register);
		fregister.getChildren().addAll(sfr,regtable);
		
        unten.getChildren().add(lst);
		unten.getChildren().add(conandreg);
		unten.getChildren().add(fregister);
	    root.setBottom(unten);
		root.setTop(oben);
		

		
		regtable.getColumns().addAll(adr0, gpr0, adr1, gpr1);
		//regtable.getColumns().addAll(str1, gpr0, adr1, gpr1)
		sfr.getColumns().addAll(sadr0, sfr0, sadr1, sfr1);
		lst.getColumns().addAll(breakpoints, lines);
		stacktable.getColumns().addAll(stkPos, stkWert);
		breakpoints.setMaxWidth(500);
		
		
        breakpoints.setCellValueFactory(new PropertyValueFactory<>("Check"));
        lines.setCellValueFactory(new PropertyValueFactory<>("Line"));
        lst.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
//        adr0.setCellValueFactory(new PropertyValueFactory<>("Adr1"));
//        gpr0.setCellValueFactory(new PropertyValueFactory<>("Wert1"));
//        adr1.setCellValueFactory(new PropertyValueFactory<>("Adr2"));
//        gpr1.setCellValueFactory(new PropertyValueFactory<>("Wert2"));
        
        adr0.setCellValueFactory(new PropertyValueFactory<>("Str1"));
        gpr0.setCellValueFactory(new PropertyValueFactory<>("Str2"));
        adr1.setCellValueFactory(new PropertyValueFactory<>("Str3"));
        gpr1.setCellValueFactory(new PropertyValueFactory<>("Str4"));
        regtable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        sadr0.setCellValueFactory(new PropertyValueFactory<>("Name1"));
        sfr0.setCellValueFactory(new PropertyValueFactory<>("Wert1"));
        sadr1.setCellValueFactory(new PropertyValueFactory<>("Name2"));
        sfr1.setCellValueFactory(new PropertyValueFactory<>("Wert2"));
        sfr.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        stkPos.setCellValueFactory(new PropertyValueFactory<>("Pos"));
        stkWert.setCellValueFactory(new PropertyValueFactory<>("Wert"));
        stacktable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);


	    //lst.setItems(data);
        
/*-------------------------------Formartierung--------------------------------*/
		lst.setMinHeight(500);
		lst.setMinWidth(700);
		lst.setMaxHeight(500);
		lst.setMaxWidth(700);
		sfr.setMinHeight(150);
		sfr.setMinWidth(300);
		sfr.setMaxHeight(150);
		sfr.setMaxWidth(300);
		regtable.setMinHeight(350);
		regtable.setMinWidth(300);
		regtable.setMaxHeight(350);
		regtable.setMaxWidth(300);
		stacktable.setMinHeight(300);
		stacktable.setMinWidth(100);
		stacktable.setMaxHeight(300);
		stacktable.setMaxWidth(100);
		filebutton.setMinWidth(100);
		filebutton.setText("Datei wählen...");
		

		run.setMinWidth(100);
		run.setText("Run");
		stop.setMinWidth(100);
		stop.setText("Stop");
		step.setMinWidth(100);
		step.setText("Step");
		reset.setMinWidth(100);
		reset.setText("Reset");
		wdogEnable.setMinWidth(100);
		wdogEnable.setText("Watchdog deaktivieren");

		
		stop.setDisable(true);
		run.setDisable(true);
		step.setDisable(true);
		reset.setDisable(true);

		
		for(int i=0; i<toggleA.length;i++) {
			toggleA[i].setDisable(true);
		}
		for(int i=0; i<toggleB.length;i++) {
			toggleB[i].setDisable(true);
		}
		
		
		
		//GridPane.setMargin(toggleB[0], new Insets(0, 0, 0, 50));
//		GridPane.setMargin(labelsB[0], new Insets(0, 0, 0, 50));
		VBox.setMargin(filebutton, new Insets(0,0,15,0));
		HBox.setMargin(toggleBoxA, new Insets(0,50,0,10));
		HBox.setMargin(wdogEnable, new Insets(0,50,0,50));
		HBox.setMargin(lst, new Insets(10, 10, 10, 10));
		VBox.setMargin(stop, new Insets(10, 100, 10, 10));
		VBox.setMargin(run, new Insets(1, 100, 1, 10));
		VBox.setMargin(step, new Insets(10, 1, 1, 10));
		VBox.setMargin(reset, new Insets(10, 1, 1, 10)); 

		primaryStage.setTitle("PIC 16F84");
		primaryStage.setScene(new Scene(root, 1300, 650));
		primaryStage.show();
	}
	/*----------------------------------------------------------------------------*/
	
	private void MCLR() {
		reg.status.set_PD(1);
		
	    reg.fReg[1] = 0;
		reg.fReg[0xB] = reg.fReg[0xB] & 1;	// INTCON
		reg.fReg[5+0x80] = 0xFF; // TRISA/B
		reg.fReg[6+0x80] = 0xFF;
		reg.fReg[1+0x80] = 0xFF; //Option
		reg.fReg[0xA] = 0;
		reg.fReg[0xA+0x80] = 0;
		
		int temp = reg.fReg[3] & 0x1F;
		temp = temp | (0b11 << 3);
		reg.fReg[3] = temp;
		reg.fReg[0x83] = temp;
		
		reg.pcReset();
	}

	

	//------------------------- general Methods ---------------------------------//
	public static void refreshReg() {

		wdTime.setText("Watchdog: " + reg.watchdog.time);
		
		wreg.setText("W-reg:	" +  Integer.toHexString( reg.wReg));
		
		systemTime.setText("Systemzeit: " + Sim.syTime.systemtime + " ms");
		
		carry.setText("C:	" +  reg.status.getC());
		digitCarry.setText("DC:	" +  reg.status.getDC());
		Z.setText("Z:	" +  reg.status.getZ());
		RP0_bit.setText("RP0:	"+ reg.status.getRP0());
		
		for(int j=0xC; j<(0x50+0xC)/2; j++) {
			int k = j + ((0x50-0xC) / 2) ;
			regtable.getItems().set(j-0xC, new FRegister(Integer.toHexString(j),Integer.toHexString(reg.fReg[j]), Integer.toHexString(k), Integer.toHexString(reg.fReg[k])) );
		}
		
		sfr.getItems().set(0, new SFR("TMR0", Integer.toBinaryString(reg.fReg[1]), "OPTION", Integer.toBinaryString(reg.fReg[1+0x80])));
		sfr.getItems().set(1, new SFR("PCL", Integer.toBinaryString((reg.fReg[2])), "PCL", Integer.toBinaryString((reg.fReg[2+0x80]))));
		sfr.getItems().set(2, new SFR("STATUS", Integer.toBinaryString((reg.fReg[3])), "STATUS", Integer.toBinaryString((reg.fReg[3+0x80]))));
		sfr.getItems().set(3, new SFR("FSR", Integer.toBinaryString((reg.fReg[4])), "FSR", Integer.toBinaryString((reg.fReg[4+0x80]))));
		sfr.getItems().set(4, new SFR("PORTA", Integer.toBinaryString((reg.fReg[5])), "TRISA", Integer.toBinaryString((reg.fReg[5+0x80]))));
		sfr.getItems().set(5, new SFR("PORTB", Integer.toBinaryString((reg.fReg[6])), "TRISB", Integer.toBinaryString((reg.fReg[6+0x80]))));
	    sfr.getItems().set(6, new SFR(" ", " ", " ", " "));
	    sfr.getItems().set(7, new SFR("EEDATA", Integer.toBinaryString((reg.fReg[8])), "EECON1", Integer.toBinaryString((reg.fReg[8+0x80]))));
	    sfr.getItems().set(8, new SFR("EEADR", Integer.toBinaryString((reg.fReg[9])), "EECON2", Integer.toBinaryString((reg.fReg[9+0x80]))));
	    sfr.getItems().set(9, new SFR("PCLATH", Integer.toBinaryString((reg.fReg[10])), "PCLATH", Integer.toBinaryString((reg.fReg[10+0x80]))));
	    sfr.getItems().set(10, new SFR("INTCON", Integer.toBinaryString((reg.fReg[11])), "INTCON", Integer.toBinaryString((reg.fReg[11+0x80]))));
		
	    // Set Prescaler of Timer0 or Watchdog
	    reg.timer0.setPrescaler();
	    reg.watchdog.setPrescaler();
	    
	    for(int i=0; i<8; i++) {
	    	stacktable.getItems().set(i, new StackTable(i, reg.stack.getArray()[i]));
	    }
	    
	    // Toggle-Buttons for PORTA based on TRISA
	    for(int i=0; i<toggleA.length; i++) {
	    		if( ((reg.fReg[5]>>i)&1) == 1) {
	    			toggleA[4-i].setSelected(true);
	    		} else {
	    			toggleA[4-i].setSelected(false);
	    		}
	    		if( ((reg.fReg[5+0x80]>>i)&1) == 1){
    				toggleA[4-i].setDisable(false);
    			} else
    				toggleA[4-i].setDisable(true);
	    }
	    for(int i=0; i<toggleB.length; i++) {
    		if( ((reg.fReg[6]>>i)&1) == 1) {
    			toggleB[7-i].setSelected(true);
    		} else {
    			toggleB[7-i].setSelected(false);
    		}
    		if( ((reg.fReg[6+0x80]>>i)&1) == 1){
				toggleB[7-i].setDisable(false);
			} else
				toggleB[7-i].setDisable(true);
	    }
  
	    //setBreakPoint();
	}
	private RadioButton cheatToggle(int i, int direction) {
		RadioButton b = new RadioButton();
		
//		b.setOnAction(e -> {
//				if(b.isSelected()) {
//					int wert = reg.fReg[direction];
//					
//					// Shift to position
//					// to set at position
//					reg.fReg[direction] = wert | (1 << i);
//					if(direction == 6 && i != 1 && i != 2 && i != 3) {
//						if(i == 0) reg.intcon.setFlag_INTF();
//						
//						else reg.intcon.setFlag_RBIF();
//					}
//					refreshReg();
//					
//				} else {
//					int wert = reg.fReg[direction];
//					reg.fReg[direction] = wert & ~(1 << i);
//					refreshReg();
//				}
//		});
		b.selectedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {

		        if (newValue && b.isSelected()) { 
		        	
					int wert = reg.fReg[direction];
					
					// Shift to position
					// to set at position
					reg.fReg[direction] = wert | (1 << i);
					if(direction == 6 && i != 1 && i != 2 && i != 3) {
						if(i == 0 && (reg.fReg[0x81]>>6 & 0b1)==1 ) reg.intcon.setFlag_INTF();
						
						else if(i!=0) reg.intcon.setFlag_RBIF();
					}
//					System.out.println("hi");
					refreshReg();


		        } else if(!b.isSelected()){
					int wert = reg.fReg[direction];
					reg.fReg[direction] = wert & ~(1 << i);
					if(direction == 6 && i != 1 && i != 2 && i != 3) {
						if(i == 0 && (reg.fReg[0x81]>>6 & 0b1)==0 ) reg.intcon.setFlag_INTF();
						
						else if(i!=0) reg.intcon.setFlag_RBIF();
					}
//					System.out.println("ih");
					refreshReg();
		        }
			}
		});
		return b;
	}

	private void firstInitilize() 
	{
		initialized = true;
		leser = new Einleser();
		
		sfr0.setCellFactory(TextFieldTableCell.forTableColumn());
		sfr1.setCellFactory(TextFieldTableCell.forTableColumn());
        sfr.setEditable(true);
		gpr0.setCellFactory(TextFieldTableCell.forTableColumn());
		gpr1.setCellFactory(TextFieldTableCell.forTableColumn());
        regtable.setEditable(true);

	    sfr.getItems().add(new SFR("TMR0", Integer.toBinaryString(reg.fReg[1]), "OPTION", Integer.toBinaryString(reg.fReg[1+0x80])));
	    sfr.getItems().add(new SFR("PCL", Integer.toBinaryString((reg.fReg[2])), "PCL", Integer.toBinaryString((reg.fReg[2+0x80]))));
	    sfr.getItems().add(new SFR("STATUS", Integer.toBinaryString((reg.fReg[3])), "STATUS", Integer.toBinaryString((reg.fReg[3+0x80]))));
	    sfr.getItems().add(new SFR("FSR", Integer.toBinaryString((reg.fReg[4])), "FSR", Integer.toBinaryString((reg.fReg[4+0x80]))));
	    sfr.getItems().add(new SFR("PORTA", Integer.toBinaryString((reg.fReg[5])), "TRISA", Integer.toBinaryString((reg.fReg[5+0x80]))));
	    sfr.getItems().add(new SFR("PORTB", Integer.toBinaryString((reg.fReg[6])), "TRISB", Integer.toBinaryString((reg.fReg[6+0x80]))));
	    sfr.getItems().add(new SFR(" ", " ", " ", " "));
	    sfr.getItems().add(new SFR("EEDATA", Integer.toBinaryString((reg.fReg[8])), "EECON1", Integer.toBinaryString((reg.fReg[8+0x80]))));
	    sfr.getItems().add(new SFR("EEADR", Integer.toBinaryString((reg.fReg[9])), "EECON2", Integer.toBinaryString((reg.fReg[9+0x80]))));
	    sfr.getItems().add(new SFR("PCLATH", Integer.toBinaryString((reg.fReg[10])), "PCLATH", Integer.toBinaryString((reg.fReg[10+0x80]))));
	    sfr.getItems().add(new SFR("INTCON", Integer.toBinaryString((reg.fReg[11])), "INTCON", Integer.toBinaryString((reg.fReg[11+0x80]))));
	    
	    //int[] stk = reg.stack.getArray();
	    for(int i=0; i<8; i++) {
	    stacktable.getItems().add(new StackTable(i, reg.stack.getArray()[i]));
	    }
	    
	    MCLR();
	}
	
	private static void configureFileChooser(final FileChooser fileChooser)
	{
		// Set title for FileChooser
	    fileChooser.setTitle("Assembler Programm");
	 
		// Get relative Directory
	    String path = System.getProperty("user.dir");
	    //      path = path.substring(0, path.lastIndexOf('\\'));
	    path += "\\microSim\\assemblerProgramme";
		
		System.out.println("Current Directory: " + path);
	      
	    fileChooser.setInitialDirectory(new File(path));
	 
	      // Add Extension Filters
	    fileChooser.getExtensionFilters().addAll(//
	              new FileChooser.ExtensionFilter("Assembler", "*.LST"), //
	              new FileChooser.ExtensionFilter("Text", "*.txt") );
	}
	public static void setBreakPoint() {
			breakpoints.getCellData(zeilen[reg.getPC()]).setSelected(true);
			run.setDisable(false);
			stop.setDisable(true);
	}

	public static void main(String[] args)
	{
		launch(args);
	}
}
