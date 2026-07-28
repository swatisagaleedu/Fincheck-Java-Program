package basicJava;

import java.io.File;
import java.util.Scanner;
public class FincheckReadAmountValue {
	public static void main(String[] args) {
		File file = new File("C:\\Users\\LENOVO\\Documents\\Amount.txt");
		Scanner sc = null;
		try {
			sc = new Scanner(file);			
		} catch (Exception e) {
			System.out.println("file not found exception");
		}
		while (sc.hasNext()) {
			try {
				int amount = Integer.parseInt(sc.next());
				if (amount > 0) {
					System.out.println("amount of transaction is "+amount);					
				} else {
					System.out.println("amount of transaction is invalid");
				}				
			} catch (Exception e) {
				System.out.println("Amount can't be in string format");
			}			
		}
	}
}
