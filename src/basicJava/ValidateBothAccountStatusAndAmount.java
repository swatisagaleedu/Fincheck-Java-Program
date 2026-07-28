package basicJava;

import java.util.Scanner;

public class ValidateBothAccountStatusAndAmount {

	public static void main(String[] args) {


		String AccountStatus = "Active";
		int balance = 15000;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your withdrawal amount ");
		int withdrawal = sc.nextInt();
		
		if ("Active".equals(AccountStatus)&&balance > withdrawal) {
			System.out.println("transaction is successful");
					
		} else {
			System.out.println("transaction got failed");
		}
	}
}

