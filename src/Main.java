import javax.swing.JOptionPane;

public class Main {
	public static void main(String[] args) {
	String izvelne;
	
	String[] darbibuSaraksts = {"Noma", "Apskatit nomu", "Apskatit inventara pieejams",
			"Aprekiņat cenu","Saglabat faila","Nolasit no faia", "Aizvērt"};
	
	do {
        izvelne = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību",
                "Darbību izvēle", JOptionPane.QUESTION_MESSAGE,
                null, darbibuSaraksts, darbibuSaraksts[0]);
        
        if (izvelne == null)
            izvelne = "Aizvērt";
	
        switch (izvelne) {
        case "Noma":
        	break;
        	
        case "Apskatit nomu":
        	break;
        	
        case "Apskatit inventara pieejams":
        	break;
        	
        case "Aprekiņat cenu":
        	break;
        	
        case "Saglabat faila":
        	break;
        	
        case "Nolasit no faia":
        	break;
        }
	 } while (!izvelne.equals("Aizvērt"));
	//String[] opcijas = (String) JOptionPane.showInputDialog(null, "Sporta inventars noma sistema",
	//"Izvēlies darbību", "Viedtālrunis", JOptionPane.QUESTION_MESSAGE,
	//null, darbibas, darbibas[0]);








//{"Izvēlies darbību", "Inventaras veidi","Nosaukums","Skaitu","Nomas ilgums"};

//if(opcijas == null) break;
}
}
