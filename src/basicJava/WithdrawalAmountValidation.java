package basicJava;

import java.util.Scanner;

public class WithdrawalAmountValidation {

	public static void main(String[] args) {

     int balance = 100000;
     
     Scanner sc = new Scanner(System.in); // object will take value from the user store in a variable
     System.out.println("Enter your Withdrawal amount : ");
     int amount = sc.nextInt();   // after the variable i am calling the object of scanner 
   //  and take value from the user and convert it to int form
     
     if (balance > amount) {
		System.out.println("Transaction is successful");
	} else {
        System.out.println("Transaction is rejected");
	}
	}

}
