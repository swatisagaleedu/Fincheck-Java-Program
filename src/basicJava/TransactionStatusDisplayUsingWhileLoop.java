package basicJava;

public class TransactionStatusDisplayUsingWhileLoop {

	public static void main(String[] args) {


		String[] status = {"successful","pending","failed"};
		
		int i = 0;   //initialization
		while (i< status.length) {        //condition  
			System.out.println(status[i]);
			i++;                            //updation
			
		}
	}

}
