package oops;
abstract class ATM1{
	public abstract void withdrawal();
	public void deposit(int amount) {
		System.out.println("Deposited amount is: "+amount);
	}
}
class ATMWithdrawalByCardNumber extends ATM1{
	@Override
	public void withdrawal() {
		System.out.println("Withdrawal is done successfully by card number");
	}
}
class ATMWithdrawalByUPI extends ATM1{
	@Override
	public void withdrawal() {
		System.out.println("Withdrawal is done successfully by UPI");
	}
}
public class FinCheckAbstractionDemo {
	public static void main(String[] args) {
    ATMWithdrawalByCardNumber atm1 = new ATMWithdrawalByCardNumber();
    atm1.withdrawal();
    atm1.deposit(1000);
    System.out.println("---------------------");
    ATMWithdrawalByUPI atm2 = new ATMWithdrawalByUPI();
    atm2.withdrawal();
    atm2.deposit(2000);
	}
}
