package basicJava;


public class PrintDatasetOfTransactionStatus {

	public static void main(String[] args) {


		String[] TransactionStatus = {"Success","pending","failed"};
			for(int i = 0; i <= 2; i++) {
			System.out.println(TransactionStatus[i]+"type has been print");
		}
	}

}
