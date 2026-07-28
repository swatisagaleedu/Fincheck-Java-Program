package basicJava;

public class PrintMissingTransactionDetails {

	public static void main(String[] args) {


		String[] transactionID = {"TXN1001","TXN1002","","TXN1004","TXN1005"};
		
		for(int i = 0;i< transactionID.length;i++) {
			if (transactionID[i].contains(""+(i+1001))) {
				System.out.println(transactionID[i]+" is found");
	
			} else {
               System.out.println("TXN"+(i+1001)+" is not found");
			}
		}
	}

}

// BODMAS --> Bracket of Div, Mult, Add & Sub

