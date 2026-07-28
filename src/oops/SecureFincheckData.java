package oops;

public class SecureFincheckData {
	
	private int Account_Number = 986745342;   //variables
    public void accountNumber() {          // method
    	System.out.println("Account Number is "+Account_Number);
    }
			public static void main(String[] args) {
			SecureFincheckData s = new SecureFincheckData();
			s.accountNumber();
	}
}
