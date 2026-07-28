package oops;

	
class Credit {
	public void Transaction(int amount) {  // is - a (Extends)
	 if (amount>0) {
		System.out.println("Transaction successful");
	} else {
		System.out.println("Transaction failed transaction amount is negative or zero");
	}	 
  }
}
class Debit extends Credit{
	
}
public class ValidateTransactionAmountUsingCreditAndDebit {

	public static void main(String[] args) {
  Debit d = new Debit ();
  d.Transaction(500);
		

	}
}

