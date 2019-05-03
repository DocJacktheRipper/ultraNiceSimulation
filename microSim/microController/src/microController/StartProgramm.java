package microController;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.io.File;


public class StartProgramm extends Application
{
	public static void main(String[] args) 
	{
//		GUI gui = new GUI();
//		gui.launch(args);
		launch(args);
	}
	
	@Override
	  public void start(Stage primaryStage) throws Exception {
	 
	      final FileChooser fileChooser = new FileChooser();
	      configuringFileChooser(fileChooser);
	 
	      TextArea textArea = new TextArea();
	      textArea.setMinHeight(70);
	 
	      Button button = new Button("Jack's File...");
	 
	      button.setOnAction(new EventHandler<ActionEvent>() {
	 
	          @Override
	          public void handle(ActionEvent event) {
	              fileChooser.showOpenDialog(primaryStage);
	          }
	      });
	 
	      VBox root = new VBox();
	      root.setPadding(new Insets(10));
	      root.setSpacing(5);
	 
	      root.getChildren().addAll(button);
	 
	      Scene scene = new Scene(root, 400, 200);
	 
	      primaryStage.setTitle("Ultra Nice Simulation");
	      primaryStage.setScene(scene);
	      primaryStage.show();
	  }
	 
	  private void configuringFileChooser(FileChooser fileChooser) {
	      // Set title for FileChooser
	      fileChooser.setTitle("Assembler Programm");
	 
	      // Set Initial Directory
//	      fileChooser.setInitialDirectory(new File("C:\\Users\\sebas\\Documents\\HS_Offenburg\\Rechnerarchitekturen\\assemblerProgramme"));
	      // Get relative Directory
	      String path = System.getProperty("user.dir");
//	      path = path.substring(0, path.lastIndexOf('\\'));
	      path += "\\microSim\\assemblerProgramme";
	      System.out.println("Current Directory: " + path);
	      
	      fileChooser.setInitialDirectory(new File(path));
	 
	      // Add Extension Filters
	      fileChooser.getExtensionFilters().addAll(//
	              new FileChooser.ExtensionFilter("Assembler", "*.LST"), //
	              new FileChooser.ExtensionFilter("Text", "*.txt") );
	  }
	 
}

