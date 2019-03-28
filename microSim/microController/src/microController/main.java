package microController;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.filechooser.FileNameExtensionFilter;

public class main {

	public static void main(String[] args) 
	{
		// Erstellung unseres FileFilters für Bilddateien
        FileNameExtensionFilter filter = new FileNameExtensionFilter("LST");         
        JFileChooser chooser = new 
            JFileChooser("c:/programmierung/beispieldateien");
        // Filter wird unserem JFileChooser hinzugefügt
        chooser.addChoosableFileFilter(filter);
        // Erzeugung eines neuen Frames mit dem Titel "Dateiauswahl"
        JFrame meinJFrame = new JFrame("Dateiauswahl");
        // Wir setzen die Breite auf 450 und die Höhe auf 300 Pixel
        meinJFrame.setSize(450,300);
        // Hole dir den ContentPane und füge diesem unseren JColorChooser hinzu
        meinJFrame.getContentPane().add(chooser);
        // Wir lassen unseren Frame anzeigen
        meinJFrame.setVisible(true);
	}
//		String dateiName = "TPicSim1.LST";
//        ladeDatei(dateiName);
//	}
//	 private static void ladeDatei(String datName) {
//
//	        File file = new File(datName);
//
//	        if (!file.canRead() || !file.isFile())
//	            System.exit(0);
//
//	            BufferedReader in = null;
//	        try {
//	            in = new BufferedReader(new FileReader(datName));
//	            String zeile = null;
//	            while ((zeile = in.readLine()) != null) {
//	                System.out.println("Gelesene Zeile: " + zeile);
//	            }
//	        } catch (IOException e) {
//	            e.printStackTrace();
//	        } finally {
//	            if (in != null)
//	                try {
//	                    in.close();
//	                } catch (IOException e) {
//	                }
//	        }
//	    }

}
