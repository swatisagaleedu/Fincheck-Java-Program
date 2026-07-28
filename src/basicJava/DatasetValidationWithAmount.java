package basicJava;

public class DatasetValidationWithAmount {

	public static void main(String[] args) {

        String transactionID[] = {"TXN1001","TXN1002","","TXN1004","TXN1005"};
        String transactioType[] = {"debit","credit","withdrawal","","debit"};
        int[] transactionAmount = {500, 5000,100,-1000,0};
        for(int i= 0; i<transactionID.length; i++) {
     	   if (transactionID[i].contains(""+(i+1001))) {
     		   System.out.println("Transaction ID :- "+transactionID[i]);				
			} else {
				System.err.println("Transaction ID :- missing or invalid");
			}
     	   if (transactioType[i].equalsIgnoreCase("debit")||transactioType[i].equalsIgnoreCase("credit")) {
     		   System.out.println("Transaction Type :- "+transactioType[i]);				
			} else {
				System.err.println("Transaction Type :- miising or invalid");
			}
     	   
     	   if (transactionAmount[i]>0) {
			System.out.println("Transaction Amount :- "+transactionAmount[i]);
		} else {
			System.err.println("Transaction Amount is either zero or invalid");

		}
     	   if (transactionID[i].contains(""+(i+1001)) && transactioType[i].equalsIgnoreCase("debit")||transactioType[i].equalsIgnoreCase("credit") && transactionAmount[i]>0) {
				System.out.println("valid transaction record");
			} else {
				System.err.println("Invalid Transaction ID or Type or omount or missing Transaction ID or type");

			}
     	   System.out.println();
     	   System.out.println("-----------------------------");
        }
		
	
	}

}
