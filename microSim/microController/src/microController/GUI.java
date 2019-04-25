package microController;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GUI extends Application implements Sim
{

	FileChooser choosing = new FileChooser();

	ListView<String> lst = new ListView<String>();

	Button run = new Button();

	Button step = new Button();

	Button filebutton = new Button();
	
	Label wreg = new Label();

	Desktop desktop = Desktop.getDesktop();

	File AssemblerText;

	BufferedReader buffer = null;

	Einleser leser = new Einleser();

	String string = null;
	
	

	@Override
	public void start(Stage primaryStage) throws IOException
	{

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
							
							lst.getItems().add(line);

							
							
						
						}
						
						for(int i = 0; i < lst.getItems().size(); i++) {
						if (lst.getItems().get(i).substring(0, 1).equals("0")) {
							lst.requestFocus();
							lst.getSelectionModel().select(i);
							lst.scrollTo(i);
							break;
						}
						}
						
						
						

						
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		});

		register.pc = 0;
		run.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			
			public void handle(final ActionEvent e)
			{

				try {
					leser.werte(AssemblerText.toString());
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				for (int i = 0; i < leser.maxBefehle; i++) {
					decoder.befehlsaufruf(i);
					wreg.setText("W-Register: " + register.wReg);
					
				}

			}
		});
		
		step.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			
			public void handle(final ActionEvent e)
			{
				
				try {
					leser.werte(AssemblerText.toString());
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
				decoder.befehlsaufruf(register.pc);
				register.pc++;
				wreg.setText("W-Register: " + register.wReg);

                
			
		    }
		});
		
		

		BorderPane root = new BorderPane();
		HBox unten = new HBox();
		VBox controls = new VBox();

		controls.getChildren().addAll(run, step, wreg);
		wreg.setText("W-Register");
		unten.getChildren().add(lst);
		unten.getChildren().add(controls);
		root.setBottom(unten);
		root.setTop(filebutton);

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

		HBox.setMargin(lst, new Insets(10, 10, 10, 10));
		VBox.setMargin(run, new Insets(1, 1, 1, 10));
		VBox.setMargin(step, new Insets(10, 1, 1, 10));

		primaryStage.setTitle("PIC 16F84");
		primaryStage.setScene(new Scene(root, 1400, 900));
		primaryStage.show();

	}

	private static void configureFileChooser(final FileChooser fileChooser)
	{
		fileChooser.setTitle("View Pictures");
		new File(System.setProperty("assemblerProgramme",
				"./microSim/assemblerProgramme"));
		fileChooser.setInitialDirectory(
				new File(System.getProperty("assemblerProgramme")));

	}

	public static void main(String[] args)
	{
		
		launch(args);
	}
}
