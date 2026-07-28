package oops;

   class AccountBalance{
	
	  private int balance = 10000;
           public int getBalance(){
    	  return balance;
    	      	  
      }
  }
                                
public class RetrieveAccountBalance {

	public static void main(String[] args) {

       AccountBalance ac = new AccountBalance();
            System.out.println(ac.getBalance());
	}

}
