package basicJava;

public class ValidateMultipleTransactionID {

	public static void main(String[] args) {


		String[] transactionID = {"TNX1001","","TNX1003","TNX1004",""};
		int ID = 0;
		
		for(int i = 1001; i <= 1005;i++) {
			if (transactionID[ID].contains(i+"")) {
				
			}else {
				System.out.println("missing value are TNX"+i);
			}
			ID++;
		
		}
	}

}
