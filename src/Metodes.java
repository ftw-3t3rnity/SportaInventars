import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.JOptionPane;


public class Metodes {

	public static void NomasNof(){
		String klientaVards, klientaNumurs, nomasDatums, izvelies, skaits;
		klientaVards=JOptionPane.showInputDialog(null, "Kliena vards",
				"Vārda ievade", JOptionPane.QUESTION_MESSAGE);
		
		
		klientaNumurs=JOptionPane.showInputDialog(null, "Kliena numurs",
				"Tālruņa ievade", JOptionPane.QUESTION_MESSAGE);
		
		nomasDatums=JOptionPane.showInputDialog(null, "Sākuma datums",
				"Datumu ievade", JOptionPane.QUESTION_MESSAGE);
		
		izvelies=JOptionPane.showInputDialog(null, "Izvelies sporta inventāru veidu",
				"Inventāra veidi", JOptionPane.QUESTION_MESSAGE);
		
		skaits=JOptionPane.showInputDialog(null, "Izvelies sporta inventāru veidu",
				"Inventāra veidi", JOptionPane.QUESTION_MESSAGE);
	}
	
	public static void apskatitNomu() {
		//return NomasNof;
	}
	
	public static void apskatitInventaru() {
		
	}
	
	public static void aprekinatCenu() {
		
	}
	
	static void saglabat(String failaNosaukums) {
		try {
			FileWriter fw=new FileWriter(failaNosaukums, true);
			PrintWriter pw=new PrintWriter(fw);
			pw.println("+".repeat(100));
			pw.close();
			JOptionPane.showMessageDialog(null, 
					"Ieraksts saglabāts "+failaNosaukums);
			
		}catch(IOException e) {
			JOptionPane.showMessageDialog(null,
					"Radās kļūda ierakstot failā!", "Kļūda",
					JOptionPane.ERROR_MESSAGE);
		}
		
	}
	
	static void nolasit(String failaNosaukums) {
		String teksts, str="";
		try {
			FileReader fr=new FileReader(failaNosaukums);
			BufferedReader br=new BufferedReader(fr);
			while((teksts=br.readLine())!=null){
				str+=teksts+"\n";
			}
			br.close();
			JOptionPane.showMessageDialog(null, str, "Faila saturs", JOptionPane.INFORMATION_MESSAGE);
		}catch(IOException e) {
			JOptionPane.showMessageDialog(null, "Kļūda nolasot failu!",
					"Kļūda!", JOptionPane.ERROR_MESSAGE);
		}
	}
	
}
