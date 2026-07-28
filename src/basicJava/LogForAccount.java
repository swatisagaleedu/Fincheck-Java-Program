package basicJava;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class LogForAccount {
	
	 public void writelog(String filepath) {  // to write the log in a text file
		 
		 File f = new File(filepath); // file path of the txt file
		 try {
			 Scanner sc = new Scanner(f); // to read the input from the user
			 FileWriter fw = new FileWriter("./Output/LogForAccount.txt"); //to write the output in a text file
			 while (sc.hasNext()) {
				 double balance = Double.parseDouble(sc.next());  //to convert the balance from string to double
				 if (balance > 0) {
					 fw.write(balance + "   Valid transaction \n");	//to write the valid transaction in the text file		
				} else {
					fw.write(balance + "    Invalid transaction \n");  //to write the valid transaction in the text file
				}
			}
			 fw.close();
		} catch (Exception e) {
           System.out.println("File not found");
		}	  	 
	 }

	public static void main(String[] args) {
		LogForAccount LOG = new LogForAccount();
		LOG.writelog("C:\\Users\\LENOVO\\Documents\\Balance.txt");
	}

}
