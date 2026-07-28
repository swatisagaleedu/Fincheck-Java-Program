package oops;

   class ATM{     // super class
	   public void checkBalance() {
		   System.out.println("Your balance is 10000");
	   }
   }
   
   class UPI extends ATM {      // sub class or base class
	   public void checkBalance() {
		   System.out.println("Your balance is 10000");
		   }
   }
public class FinCheckOverRiding {
	public static void main(String[] args) {

       UPI upi = new UPI();
       upi.checkBalance();
      }
}
