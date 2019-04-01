package microController;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;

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
public class FileReading extends JFrame {
    private JButton buttonBrowse;
 
    public FileReading() {
    	openFileDirected();
//        super("Demo File Type Filter");
//        setLayout(new FlowLayout());
//        buttonBrowse = new JButton("Browse...");
//        buttonBrowse.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent arg0) {
//                showOpenFileDialog();
//            }
//        });
//        getContentPane().add(buttonBrowse);
//        setSize(300, 100);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setVisible(true);
    }
 
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { }
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FileReading();
            }
        });
    }
 
    private void showOpenFileDialog() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Assembler Programme", "LST", "lst"));
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Textdateien", "txt"));
        fileChooser.setAcceptAllFileFilterUsed(true);
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();
            System.out.println("Selected file: " + selectedFile);
            try {
				ausgabe(selectedFile);
			} catch (IOException e) {
				showOpenFileDialog();
			}
        }
    }
    
    private void openFileDirected() {
    	
    	JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File("microSim/assemblerProgramme"));
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Assembler Programme", "LST", "lst"));
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Textdateien", "txt"));
        fileChooser.setAcceptAllFileFilterUsed(true);
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();
            System.out.println("Selected file: " + selectedFile);
            try {
				ausgabe(selectedFile);
			} catch (IOException e) {
				showOpenFileDialog();
			}
        }
    }
    
    public void ausgabe(String file) throws IOException {
		
	    
		BufferedReader buffer = new BufferedReader(new FileReader(file));
		
		String line;
		while ((line = buffer.readLine()) != null) {
			System.out.println(line);
		}
		werte(buffer);
		buffer.close();
		
	}
	
	
	public void werte(BufferedReader buffer) throws IOException {
		String line;
		int i = 0;
		while ((line = buffer.readLine()) != null) {
			if(line.substring(0, 1).equals("0")) {
				
				String befehl = line.substring(5, 9);
				main.programmBefehle[i] = Integer.parseInt(befehl, 16);
	
//				System.out.println(line);
//				System.out.println(befehle[i]);
				i++;
			}
		}
		buffer.close();
	}
}