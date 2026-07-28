package oops;

public class ReusableValidationAmountLogic {
		public void transactionAmountValidation(int transactionAmount ) {
          if (transactionAmount > 0) {
			System.out.println("transaction successful");
		} else {
            System.out.println("transaction failed");
		    }
		}
			
		public void transactionAmountValidation1() {
			int transactionAmount = 500;
					if (transactionAmount > 0) {
						System.out.println("transaction successful");
					} else {
                        System.out.println("transaction failed");
					}
		}
					
	public static void main(String[] args) {

       ReusableValidationAmountLogic va = new ReusableValidationAmountLogic();
       va.transactionAmountValidation(500);
       va.transactionAmountValidation(1000);
       va.transactionAmountValidation(-500);
       va.transactionAmountValidation(0);
       System.out.println("-------------------------");
       va.transactionAmountValidation1();
       va.transactionAmountValidation1();
       va.transactionAmountValidation1();
		
	}

}
