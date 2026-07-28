package oops;

public class ValidationInATMWithUPIAndCardNumber {
	
	public void UPIAndCardNumberTransaction(String UPIID) {
		System.out.println("User doing transaction with UPI ID");
		System.out.println("Your UPI ID is "+UPIID);
	}

	public void UPIAndCardNumberTransaction(long CardNumber) {
		System.out.println("User doing transaction with card number");
		System.out.println("Your card number is "+CardNumber);
	}
	
	public static void main(String[] args) {
		ValidationInATMWithUPIAndCardNumber ud = new ValidationInATMWithUPIAndCardNumber();
		ud.UPIAndCardNumberTransaction(11133335555555l);


		
	}

}
