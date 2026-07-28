package basicJava;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class FincheckFileAccess {

	public static void main(String[] args) throws Exception {
   // throws is an mechanism to handle the error at compile time.
// it will throw the error to the calling method. In this case, it will throw the error to JVM.

		FileInputStream file = new FileInputStream("C:\\Users\\LENOVO\\Downloads\\transactions data.csv");
		
		Thread.sleep(5000);  // it will pause the execution of the program for 5 seconds .
		System.out.println("hello");
		Thread.sleep(5000);
		System.out.println("Good morning");

	}

}
