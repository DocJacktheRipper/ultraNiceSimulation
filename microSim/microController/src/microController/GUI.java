package microController;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GUI extends Application implements Sim
{

	FileChooser choosing = new FileChooser();

	TableView<LstLine> lst = new TableView<LstLine>();

	Button run = new Button();

	Button step = new Button();
	
	Button reset = new Button();

	Button filebutton = new Button();
	
	Label wreg = new Label();

	Desktop desktop = Desktop.getDesktop();

	File AssemblerText;

	BufferedReader buffer = null;

	Einleser leser = new Einleser();

	String string = null;
	
	int zeile = 0;
	
    
    TableColumn<LstLine, RadioButton> breakpoints = new TableColumn<>("BP");

    TableColumn<LstLine, String> lines = new TableColumn<LstLine, String>("LST");

   
	
	

	@Override
	public void start(Stage primaryStage) throws IOException
	{
	    ObservableList<LstLine> data = FXCollections.observableArrayList(
	           		            
	    );
		

		filebutton.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(final ActionEvent e)
			{
				configureFileChooser(choosing);
				AssemblerText = choosing.showOpenDialog(primaryStage);
				if (AssemblerText != null) {
					buffer = null;
					try {
						buffer = new BufferedReader(new FileReader(AssemblerText));
					} catch (FileNotFoundException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}
					try {
						
						String line;
						while ((line = buffer.readLine()) != null) {

							//lst.getItems().add(line);
							int nextIndex = lst.getSelectionModel().getSelectedIndex() + 1;
					        lst.getItems().add(nextIndex, new LstLine(line, new RadioButton()));
					        lst.getSelectionModel().select(nextIndex);

						}
						
//						for(int i = 0; i < lst.getItems().size(); i++) {
//							if (((String) lst.getItems().get(i)).substring(0, 1).equals("0")) {
//								lst.requestFocus();
//								lst.getSelectionModel().select(i);
//								lst.scrollTo(i);
//								zeile = i;
//								break;
//							}
//						}
						for(int j = 0; j < lst.getItems().size(); j++) {
						if(lines.getCellData(j).substring(0, 1).equals("0")) {
							lst.requestFocus();
							lst.getSelectionModel().select(j);
							lst.scrollTo(j);
							zeile = j;
							break;
						}
						}
						
						
						leser.werte(AssemblerText.toString());

						
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		});

		reg.pc = 0;
		run.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			
			public void handle(final ActionEvent e)
			{


				for (int i = 0; i < leser.maxBefehle; i++) {
					decoder.befehlsaufruf(i);
					wreg.setText("W-reg: " + reg.wReg);
					
				}

			}
		});
		
		step.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			
			public void handle(final ActionEvent e)
			{

				
				
				decoder.befehlsaufruf(reg.pc);
				wreg.setText("W-reg: " + reg.wReg);

//				for(int i = zeile + 1; i < lst.getItems().size(); i++) {
//				if (!((String) lst.getItems().get(i)).substring(0, 1).equals(" ")) {
//					lst.requestFocus();
//					lst.getSelectionModel().select(i);
//					lst.scrollTo(i);
//					zeile = i;
//					break;
//				}
//				}
				
//				for(int j = zeile + 1; j < lst.getItems().size(); j++) {
//				if(!lines.getCellData(j).substring(0, 1).equals(" ")) {
				
					lst.requestFocus();
					lst.getSelectionModel().select(zeilen[reg.pc]);
					//lst.scrollTo(reg.pc);
//					zeile = j;
//					break;
//				}
//				}
			
		    }
		});
		
		reset.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			
			public void handle(final ActionEvent e)
			{
			    reg.pc = 0;
			    reg.wReg = 0;
			    leser.maxBefehle = 0;
			    
				lst.requestFocus();
				lst.getSelectionModel().select(zeilen[0]);
		    }
		});
		
		lst.setOnMouseClicked(null);
		
		

		BorderPane root = new BorderPane();
		HBox unten = new HBox();
		VBox controls = new VBox();

		controls.getChildren().addAll(run, step, reset, wreg);
		wreg.setText("W-register");
		unten.getChildren().add(lst);
		unten.getChildren().add(controls);
		root.setBottom(unten);
		root.setTop(filebutton);

		lst.getColumns().addAll(breakpoints, lines);
		breakpoints.setMaxWidth(500);
		
		

		
        breakpoints.setCellValueFactory(new PropertyValueFactory<>("Check"));
        lines.setCellValueFactory(new PropertyValueFactory<>("Line"));
        lst.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

	    lst.setItems(data);
        
/*-------------------------------Formartierung--------------------------------*/
		lst.setMinHeight(500);
		lst.setMinWidth(700);
		lst.setMaxHeight(500);
		lst.setMaxWidth(700);
		filebutton.setMinWidth(100);
		filebutton.setText("Datei wählen...");

		run.setMinWidth(100);
		run.setText("Run");
		step.setMinWidth(100);
		step.setText("Step");
		reset.setMinWidth(100);
		reset.setText("Reset");

		
		
		HBox.setMargin(lst, new Insets(10, 10, 10, 10));
		VBox.setMargin(run, new Insets(1, 1, 1, 10));
		VBox.setMargin(step, new Insets(10, 1, 1, 10));
		VBox.setMargin(reset, new Insets(10, 1, 1, 10)); 

		primaryStage.setTitle("PIC 16F84");
		primaryStage.setScene(new Scene(root, 1400, 900));
		primaryStage.show();
/*----------------------------------------------------------------------------*/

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

	public static void main(String[] args)
	{
		
		launch(args);
	}
}
