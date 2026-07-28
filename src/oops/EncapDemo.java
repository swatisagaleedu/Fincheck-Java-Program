package oops;

     class fincheckData{
    	 private int balance = 1000;
    	 public String name = "disha";
    	 public int getBalance() {
    		 return balance;
       	 }
    	 public void setBalance(int balance) {
    		 this.balance = balance;
   //              lhs   =  RHS
   //             var    = value
    	 }
     }
    
public class EncapDemo {

	public static void main(String[] args) {
		
     fincheckData fd = new fincheckData();
     
     System.out.println(fd.name);
     
     fd.name = "Gaurav";
     
     System.out.println(fd.name);
     
     System.out.println("old balance "+fd.getBalance());
     
     fd.setBalance(5000);
     
     System.out.println("new balance "+fd.getBalance());
     
	}

}
