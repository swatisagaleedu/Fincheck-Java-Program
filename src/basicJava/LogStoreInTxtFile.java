package basicJava;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class LogStoreInTxtFile {
	public static void main(String[] args) throws Exception {
		File f = new File("C:\\Users\\LENOVO\\Documents\\Amount.txt");
		FileWriter fw = new FileWriter("C:\\Users\\LENOVO\\Documents\\log.txt");
		Scanner sc = new Scanner(f);
		while (sc.hasNext()) {
			try {
				int amount = Integer.parseInt(sc.next());
				if (amount > 0) {
					fw.write("amount of transaction is "+amount+"\n");					
				} else {
					fw.write("amount of transaction is invalid\n");
				}								
			} catch (Exception e) {
				fw.write("amount can't be in string format\n");
			}			
		}
		fw.close();
	}
}
