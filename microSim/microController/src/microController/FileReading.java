package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
 
/**
 * Demo of file extension filter. Applied since Java 1.6
 * @author www.codejava.net
 *
 */
public class FileReading extends JFrame 
{
    private JButton buttonBrowse;
    public int effectiveCommands;
 
    public FileReading() throws IOException {
    	String file = openFileDirected();
    	ausgabe(file);
    	
//    	// Liest neue Datei ein, durch FileChooser
//        try {
//            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//        } catch (Exception e) { }
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                new FileReading();
//            }
//        });
    }
 
	/* Initialises the Array of program operations with the Operation addresses.
	 * 
	 */
	public void werte(String file) throws IOException 
	{
		BufferedReader buffer = new BufferedReader(new FileReader(file));
		String line;
//		int maxSize = 0;
//		line = buffer.readLine();
//		while ( line.substring(0, 1).contentEquals("0")) {
//			maxSize++;
//		}
//		main.programmBefehle = new int[maxSize];
		
		int i = 0;
		while ((line = buffer.readLine()) != null) {
			if(line.substring(0, 1).equals("0")) {
				
				String befehl = line.substring(5, 9);
				main.programmBefehle[i] = Integer.parseInt(befehl, 16);
	
				System.out.println(line);
				System.out.println(main.programmBefehle[i]);
				i++;
			}
		}
		System.out.println("Länge: " + main.programmBefehle.length);
		buffer.close();
	}
	
	
	
	public void ausgabe(String file) throws IOException 
	{    
		BufferedReader buffer = new BufferedReader(new FileReader(file));
		
		String line;
		while ((line = buffer.readLine()) != null) {
			System.out.println(line);
		}
		werte(file);
		buffer.close();
	}
	
	
	
	// Einlesen
    
    private String openFileDirected() {
    	
    	JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File("microSim/assemblerProgramme"));
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Assembler Programme", "LST", "lst"));
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Textdateien", "txt"));
        fileChooser.setAcceptAllFileFilterUsed(true);
        int result = fileChooser.showOpenDialog(this);
        String selectedFile = "";
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile().getAbsolutePath();
            System.out.println("Selected file: " + selectedFile);
        }
        return selectedFile;
    }
    
//    private void showOpenFileDialog() 
//	{
//		// Neuer FileChooser aufgebaut
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
//        // Filter
//        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
//        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Assembler Programme", "LST", "lst"));
//        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Textdateien", "txt"));
//        fileChooser.setAcceptAllFileFilterUsed(true);
//        
//        int result = fileChooser.showOpenDialog(this);
//        if (result == JFileChooser.APPROVE_OPTION) {
//            String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();
//            System.out.println("Selected file: " + selectedFile);
//            try {
//				ausgabe(selectedFile);
//			} catch (IOException e) {
//				showOpenFileDialog();
//			}
//        }
//    }
}