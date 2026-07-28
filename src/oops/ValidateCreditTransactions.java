package oops;
class Status{
	public void ValidateStatus(String status) {
		if (status.equalsIgnoreCase("Active")) {
			System.out.println("transaction can be perform");
		} else {
			System.out.println("transaction can't be perform because account is "+status);
		}
	}
}
class Amount extends Status{
	public void validationAmount(int amount) {
		if (amount>0) {
			System.out.println("Transaction successful");
		} else {
			System.out.println("Transaction failed transaction amount is negative or zero");
		}
	}
}

class Credit1 extends Amount{
	
}
public class ValidateCreditTransactions {
		public static void main(String[] args) {
      Credit1 c = new Credit1();
     c.ValidateStatus("Active");
      c.validationAmount(500);
	}
}
