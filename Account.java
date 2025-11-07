package atm;

public class Account {
			private String username;
			private String location;
			private String accountnumber;
			private String pin;
			private double balance;
		public Account(String username,String location,String accountnumber,String pin, double balance)
		{
			this.username=username;
			this.location=location;
			this.accountnumber=accountnumber;
			this.pin=pin;
			this.balance=balance;
		}
		public String getusername() {
		return username;
		}
		
		public String getlocation()
		{
			return location;
		}
		
		public String getAccountNumber()
		{
			return accountnumber;
		}
		public String getpin()
		{
			return pin;
		}
		public double getbalance()
		{
			return balance;
		}
	
		public void setUsername(String username) {
			this.username = username;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public void setAccountnumber(String accountnumber) {
			this.accountnumber = accountnumber;
		}
		public void setPin(String pin) {
			this.pin = pin;
		}
		public void setBalance(double balance) {
			this.balance = balance;
		}
		public String toString() {
			return getusername()+"\n"+getlocation()+"\n"+getAccountNumber()+"\n"
					+getpin()+"\n"+getbalance();
		}

}
		
		
		
		
		
		

