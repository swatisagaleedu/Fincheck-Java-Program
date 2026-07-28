package basicJava;

import java.io.File;
import java.util.Scanner;

public class ReadingTxtFile {
	
	public void ReadTxt(String filePath) {
		
		File f = new File(filePath);
		try {
			Scanner sc = new Scanner(f);
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
			
		} catch (Exception e) {
			System.out.println("file not found");

		}
				
	}

	public static void main(String[] args) {

		ReadingTxtFile txt = new ReadingTxtFile();
		txt.ReadTxt("C:\\Users\\LENOVO\\Desktop\\Transaction Fincheck..txt");
		
	}

}
