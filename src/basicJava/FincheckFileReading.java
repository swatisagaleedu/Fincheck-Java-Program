package basicJava;

import java.io.FileInputStream;
import java.util.Scanner;

public class FincheckFileReading {

	public static void main(String[] args) {

		try {
			FileInputStream file = new FileInputStream("C:\\Users\\LENOVO\\Downloads\\transactions data.csv");
			Scanner sc = new Scanner(file);
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());				
			}			
		} catch (Exception e) {
			System.out.println("File not found exception");
		}

	}

}
