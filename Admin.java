package atm;
import java.util.Scanner;

public class Admin {
	
private static final String ADMIN_PIN = "1234";
private static final String ADMIN_Name="Rushitha";
static Account[] acc=new Account[10];
static int account=0;
Scanner sc=new Scanner(System.in);
public boolean login(String enteredPin) {
    return ADMIN_PIN.equals(enteredPin);
}
public boolean login1(String enteredName) {
    return ADMIN_Name.equals(enteredName);
}

public void addAccount()
{
	System.out.println("enter usrename");
	String username=sc.nextLine();
	System.out.println("enter location");
	String location=sc.nextLine();
	System.out.println("enter AccoutnNumber");
	String AccountNumber=sc.nextLine();
	System.out.println("enter pin");
	String pin=sc.nextLine();
	System.out.println("enter balance");
	Double balance=sc.nextDouble();
    Account ac=new Account(username,location,AccountNumber,pin,balance);
    acc[account++]=ac;
    System.out.println("account created sucessfully");
}
public void viewAllAccounts()
{
	if(account>0)
	{
		for(int i=0;i<account;i++)
		{
			System.out.println(acc[i].getAccountNumber());
			
		}
	}
		else
		{
			System.out.println("account not exists");
		}
	}
	public void deleteAccount()
	{
		if(account>0)
		{
		System.out.println("enter account number");
		String accno=sc.next();
		boolean found=true;
		for(int i=0;i<account;i++)
		{
			if(acc[i].getAccountNumber().equals(accno))
			{
				acc[i]=acc[account-1];
				account--;
				found=false;
			}
		}
		if(found)
		{
			System.out.println("not found");
		}
		else
		{
			System.out.println("deleted");
		}
	}
	else
	{
		System.out.println("account not found");
	}
	
}
	
}

    
    
    
    