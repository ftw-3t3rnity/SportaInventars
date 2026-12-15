import javax.swing.JOptionPane;

public class Main {
	public static void main(String[] args) {
	String izvelne;
	
	String[] darbibuSaraksts = {"Noformēt nomu", "Apskatit nomu", "Apskatit inventara pieejams",
			"Aprekiņat cenu","Saglabat faila","Nolasit no faia", "Aizvērt"};
	
	do {
        izvelne = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību",
                "Darbību izvēle", JOptionPane.QUESTION_MESSAGE,
                null, darbibuSaraksts, darbibuSaraksts[0]);
        
        if (izvelne == null)
            izvelne = "Aizvērt";
	
        switch (izvelne) {
        case "Noformēt nomu":
        	Metodes.Nomas();
        	break;
        	
        case "Apskatit nomu":
        	Metodes.apskatitNomu();
        	break;
        	
        case "Apskatit inventara pieejams":
        	Metodes.apskatitInventru();
        	break;
        	
        case "Aprekiņat cenu":
        	Metodes.aprekinetCenu();
        	break;
        	
        case "Saglabat faila":
        	Metodes.saglabatfaila();
        	break;

        case "Nolasit no faia":
        	Metodes.nolasitNoFaila();
        	break;
        }
	 } while (!izvelne.equals("Aizvērt"));
   }
}
