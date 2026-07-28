package oops;

public class PrintCustomerName {
	
	 public void customerNameValidation(String customerName) {
		 System.out.println("Customer Name is "+customerName);
		 if (customerName.length()>1) {
			System.out.println("Customer name is more than 1 character");
			
			if (customerName.contains("@")||customerName.contains(",")) {
				System.out.println("Customer name is invalid");
						
			} else {
				System.out.println("Customer name is less than or equal to 1 character");
 			}
		} else {
			System.out.println("Customer name is less than or equal to 1 character");

		}
	 }
	 
	public static void main(String[] args) {
		PrintCustomerName p = new PrintCustomerName();
		p.customerNameValidation("Gaurav");
		System.out.println("----------------------");
		p.customerNameValidation("Disha");
		System.out.println("---------------------------");
		p.customerNameValidation("Hem@nt");
	}

}
