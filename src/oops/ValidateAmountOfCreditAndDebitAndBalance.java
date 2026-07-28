package oops;

class AmountValidation{
	
	public String amount(int amount) {
		if (amount>0) {
			return "Successful";			
		} else {
			return "Failed";
		}
	}
}
class CreditAmountValidation extends AmountValidation{
	public void transaction(int amount) {
		System.out.println("transaction is "+amount(amount));
	}
}
class DebitAmountValidation extends AmountValidation{
	public void transaction(int amount) {
		System.out.println("transaction is "+amount(amount));
	}
}
class BalanceAmountValidation extends AmountValidation{
	public void balanceAndtransactionValidation(int amount) {
		int balance = 100000;
		if (balance>amount) {
			System.out.println("transaction is "+amount(amount));
		} else {
			System.out.println("insufficient balance");
		}
	}
}
public class ValidateAmountOfCreditAndDebitAndBalance {
	public static void main(String[] args) {
		DebitAmountValidation d = new DebitAmountValidation();
		d.transaction(500);
		CreditAmountValidation c = new CreditAmountValidation();
		c.transaction(-1000);
		BalanceAmountValidation b = new BalanceAmountValidation();
		b.balanceAndtransactionValidation(10000);
	}

}
