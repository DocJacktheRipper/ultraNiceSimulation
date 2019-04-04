package microController;





import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GUI extends Application implements Sim{

	FileChooser choosing = new FileChooser();
TextArea lst = new TextArea();
Button action = new Button();
Button step = new Button();
Button filebutton = new Button();
Desktop desktop = Desktop.getDesktop();
File AssemblerText;
BufferedReader buffer = null;


Einleser leser = new Einleser();

String string = null;

	
	
	
	
	@Override
	public void start(Stage primaryStage) throws IOException {
		
        filebutton.setOnAction(
                new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(final ActionEvent e) {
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
								lst.setText(leser.text(buffer));
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
                        }
                    }
                });
        
        action.setOnAction(
                new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(final ActionEvent e) {

                    for(int i=0; i<leser.maxBefehle; i++) {
                    	decoder.befehlsaufruf(i);
                    }
                    	
                   }
                });
        
        
		
	

	    
	    
	    
	    BorderPane root = new BorderPane();
	    HBox unten = new HBox();
	    VBox controls = new VBox();
	    

	
	    
	    
        controls.getChildren().addAll(action, step);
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
	    
	    action.setMinWidth(100);
	    action.setText("Run");
	    step.setMinWidth(100);
	    step.setText("Step");
	    
	    HBox.setMargin(lst, new Insets(10,10,10,10));
	    VBox.setMargin(action, new Insets(1,1,1,100));
	    VBox.setMargin(step, new Insets(10,1,1,100));
	  
	    primaryStage.setTitle("PIC 16F84");
	    primaryStage.setScene(new Scene(root, 1400, 900));
	    primaryStage.show();
	    
	    
	}

    private static void configureFileChooser(final FileChooser fileChooser){                           
    fileChooser.setTitle("View Pictures");
    new File(System.setProperty("assemblerProgramme", "./microSim/assemblerProgramme"));
    fileChooser.setInitialDirectory(new File(System.getProperty("assemblerProgramme"))); 


}
	
	
	
	
	public static void main(String[] args) {
	     launch(args);
	}
}


