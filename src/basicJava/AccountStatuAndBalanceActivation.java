package basicJava;

import java.util.Scanner;

public class AccountStatuAndBalanceActivation {

	public static void main(String[] args) {

        int balance = 10000;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your account status type 1 for Active or type 2 for Blocked or type 3 for reactive");
        int status = sc.nextInt();
        
        if (status==1) {
        	System.out.println("Enter your Withdrawal Balance : ");
        	int amount = sc.nextInt();
        	if (balance > amount) {
				System.out.println("transaction successful");
			} else {
				System.out.println("transaction rejected");

			}
        }
        	else if (status == 2) {
				System.out.println("account is blocked");
				
			}
        	else if (status == 3) {
				System.out.println("account is inactive");
			}
				
			
		 else {
        System.out.println("invalid status has been typed");
        
		}

	}

}
