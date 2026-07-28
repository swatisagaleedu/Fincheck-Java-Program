package oops;

class FincheckDetails{
	
	private int Account_Number = 987718071;
	public String CustomerName = "Swati";
	
	public void callingPrivate() {
		System.out.println(Account_Number);
	}
}

public class FincheckDetailsCalling {
	
	public static void main(String[] args) {
		FincheckDetails f = new FincheckDetails();
		System.out.println(f.CustomerName);
		
	}
	
}
