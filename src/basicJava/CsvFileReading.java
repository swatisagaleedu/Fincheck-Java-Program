package basicJava;

import java.io.File;
import java.util.Scanner;

public class CsvFileReading {
	
	public void fileRead(String FilePath) {
		File read = new File(FilePath);
		try {
			Scanner sc = new Scanner(read);
			while (true) {
				System.out.println(sc.nextLine());
			}
		} catch (Exception e) {
     System.out.println("File not Found");		
         }
	}

	public static void main(String[] args) {

     CsvFileReading csv = new CsvFileReading();
     csv.fileRead("C:\\Users\\LENOVO\\Downloads\\Fincheck Account.csv");
	}

}
