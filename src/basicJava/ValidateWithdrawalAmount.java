package basicJava;

import java.util.Scanner;

public class ValidateWithdrawalAmount {

	public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);
  System.out.println("Enteryour withdrawal amount : ");
  int amount = sc.nextInt();
  
  if (amount > 0) {
	System.out.println("Transaction is Successful");
} else {
    System.out.println("Transaction got rejected");
}
	}

}
