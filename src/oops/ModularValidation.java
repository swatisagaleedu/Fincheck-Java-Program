package oops;
public class ModularValidation {

	private int accountBalance = 10000;
	 public void AccountBalance(int Amount) {
		 
		 if (Amount >0) {
			System.out.println("Amount is greater than Zero");
		} else {
			System.out.println("Amount is less than or equal to Zero");
		}
	 }
	  	 public void amountTransaction(int amount) {
		 if (accountBalance > amount) {
			 System.out.println("Balance is greater than Amount");
		} else {
			System.out.println("Balance is less than Amount");
		}
	 }
	 		public static void main(String[] args) {

       ModularValidation md = new ModularValidation();
       md.amountTransaction(500);
       System.out.println("------------------------");
       md.AccountBalance(566);
	}

}
