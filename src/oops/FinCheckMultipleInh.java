package oops;

interface ATM2{
	public void checkBalance();
	public void withdrawal();
		
}
interface UPI1{
	public void checkBalance();
}
class Bank implements ATM2 , UPI1{
	@Override
	public void checkBalance() {
           System.out.println("Your balance is 10000");
   	}
	@Override
	public void withdrawal() {
		System.out.println("Withdrawal is done successfully");
	}
}
public class FinCheckMultipleInh {
	public static void main(String[] args) {
		Bank bank = new Bank();
		bank.checkBalance();
		bank.withdrawal();
	}

}
