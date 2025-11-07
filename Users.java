package atm;
import java.util.*;
public class Users {
	Scanner sc=new Scanner(System.in);
   	Account ac;
	
	public  boolean authenticateUser(String accountNum,Account acc[]) {
		for(int i=0;i<Admin.account;i++) {
			if(acc[i].getAccountNumber().equals(accountNum)) {
				ac=acc[i];
				return true;
			}
		}
		return false;
		
		}
		public void withdraw() {
			System.out.println("enter withdraw amount: ");
			int withdrawamount=sc.nextInt();
			if(withdrawamount>0 && ac.getbalance()>withdrawamount) {
				double balance = ac.getbalance()-withdrawamount;
				ac.setBalance(balance);
				System.out.println("Amount sucessfully withdrawed");
			}
			else {
				System.out.println("enter valid amount!");
			}
		
		}
		public void deposit() {
			System.out.println("enter amount to deposit: ");
			int amount=sc.nextInt();
			if(amount>0) {
				double balance = ac.getbalance()+amount;
				ac.setBalance(balance);
				System.out.println("Sucessfully Deposited");
			}
			else {
				System.out.println("enter valid amount to deposit!");
			}
		}
		public double checkBalance() {
			return ac.getbalance();
		}
	

}

