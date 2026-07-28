package basicJava;

import java.util.Scanner;

public class TransactionTypeValidation {

	public static void main(String[] args) {
 
	String TransactionType = "debit";
	
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter your Transaction Type = ");
	String CustomerTransactionType = sc.next();
	if (TransactionType.equalsIgnoreCase(CustomerTransactionType)) {
		System.out.println("Transaction Type is valid");
	}
		

	}

}
