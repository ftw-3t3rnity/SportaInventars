import java.io.File;

import javax.swing.JOptionPane;

public class Main {
	public static void main(String[] args) {
	String izvele, failaNosaukums = System.getProperty("user.home") + File.separator
			+ "Desktop" + File.separator + "nomas.txt";
	
	String[] darbibuSaraksts = {"Noformēt nomu", "Apskatit nomu", "Apskatit inventara pieejams",
			"Aprekiņat cenu","Saglabat faila","Nolasit no faia", "Aizvērt"};
	
	do {
        izvele = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību",
                "Darbību izvēle", JOptionPane.QUESTION_MESSAGE,
                null, darbibuSaraksts, darbibuSaraksts[0]);
        
        if (izvele == null)
            izvele = "Aizvērt";
	
        switch (izvele) {
        case "Noformēt nomu":
        	Metodes.NomasNof();
        	break;
        	
        case "Apskatit nomu":
        	Metodes.apskatitNomu();
        	break;
        	
        case "Apskatit inventara pieejams":
        	Metodes.apskatitInventaru();
        	break;
        	
        case "Aprekiņat cenu":
        	Metodes.aprekinatCenu();
        	break;
        	
        case "Saglabat faila":
        	Metodes.saglabat(failaNosaukums);
        	break;

        case "Nolasit no faia":
        	Metodes.nolasit(failaNosaukums);
        	break;
        }
	 } while (!izvele.equals("Aizvērt"));
   }
}
