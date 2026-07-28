package basicJava;

import java.io.File;
import java.util.Scanner;

public class ReadingCsvFile {
	
	public void read(String filePath) {
		
		File f = new File(filePath);
		try {
			Scanner sc = new Scanner(f);
			sc.nextLine();
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
 		   }
			
		} catch (Exception e) {
       System.out.println("file not found");		
      }
		
	}
		
	public static void main(String[] args) {

		ReadingCsvFile csv = new ReadingCsvFile();
		csv.read("C:\\Users\\LENOVO\\Downloads\\transactions data.csv");
	}

}
