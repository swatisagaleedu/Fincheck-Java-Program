package basicJava;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class ValidationAmountAndStoreOutputInTxtFile {
	
	public void writeTxt(String filePath) {
		
		File f = new File(filePath);
		try {
			Scanner sc = new Scanner(f);
			sc.nextLine();
//			for (int i=0; i < transactionData.length; i++) {
//				System.out.println(transactionData[i]);
//			}
			FileWriter fw = new FileWriter("./Output/ValidateAmountOutput.txt");
			while (sc.hasNextLine()) {
				String[] transactionData = sc.nextLine().split(",");
				fw.write(transactionData[0]+ "  "+transactionData[3]);
				try {
					Double amount = Double.parseDouble(transactionData[3]);
					// to convert the amount from string to double
					if (amount>0) {
						fw.write("   Valid transaction \n");
						//to write the valid transaction in the text file
					} else {
						fw.write("    Invalid transaction \n");
						//to write the invalid transaction in the text file						
					}
					
				} catch (Exception e) {
                     fw.write("  invalid transaction\n");
				}
			}
			fw.close();
				
	      } catch (Exception e) {
           System.out.println("file not found");
		}
   }
	public static void main(String[] args) {

   ValidationAmountAndStoreOutputInTxtFile transaction = new ValidationAmountAndStoreOutputInTxtFile();
   transaction.writeTxt("C:\\Users\\LENOVO\\Downloads\\transactions data.csv");
	}

}
