package basicJava;

import java.util.Scanner;

public class TransactionAmountValidation {

	public static void main(String[] args) {

// Scanner --> to take value from user we use scanner
		
//	Scanner ---> object --> new copy
		
		Scanner sc = new Scanner(System.in); // this object is ready to take value from the user because of system
		System.out.println("enter your transaction amount : ");
		int transactionAmount = sc.nextInt(); // "12345" --> 12345
		
		if (transactionAmount > 0) {
			System.out.println("user transaction amount is valid");
		}
		
		
		
			

	}

}
