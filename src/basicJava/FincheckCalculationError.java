package basicJava;

public class FincheckCalculationError {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;
		
		try {                 //try block an mechanism to handle the error by throwing it t catch block.
			System.out.println(a/b);
		} catch (ArrayIndexOutOfBoundsException e) {  // catch block - it will catch the error and handle it.
			System.out.println(e.getMessage());
		}finally {      // finally block - it will execute the code in this block irrespective of error or no error.
			System.out.println("Hi");
		}
	}
}
