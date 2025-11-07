package atm;

import java.util.Scanner;

public class Operations {

	Scanner sc = new Scanner(System.in);
	Admin ad = new Admin();
	Users us = new Users();
		public void login()
		{
			System.out.println("enter the adminpin");
			String ADMIN_PIN=sc.next();
			boolean login=ad.login(ADMIN_PIN);
			if(login)
			{
			System.out.println(ConsoleClass.GREEN + "admin login sucessfully");
			while (true) {
				System.out.println(ConsoleClass.BLUE + "1.creataccount\n" + "2.view\n" + "3.del\n" + "4.exit");
				System.out.println("select abv ch");
				int ch = sc.nextInt();

				switch (ch) {
				case 1:
					ad.addAccount();
					break;
				case 2:
					ad.viewAllAccounts();
					break;
				case 3:
					ad.deleteAccount();
					break;
				case 4:
					return;
				default:
					System.out.println(ConsoleClass.YELLOW + "enter vaild:");
				}
			}

		} else {
			System.out.println(ConsoleClass.RED + "invalid pin");
		}
	}

	public void userLogin(String accountNum) {
		System.out.println("enter account number");
		String userAcc = sc.next();
		boolean found = us.authenticateUser(userAcc, Admin.acc);
		if (found) {
			System.out.println(ConsoleClass.GREEN + "user login sucessfully");
			while (true) {
				System.out.println("1.withdraw\n" + "2.viw\n" + "3.deposit\n" + "4.exit");
				System.out.println("select abv ch");
				int ch = sc.nextInt();

				switch (ch) {
				case 1:
					us.withdraw();
					break;
				case 2:
					System.out.println("current balance:" + us.checkBalance());
					us.checkBalance();
					break;
				case 3:
					us.deposit();
					break;
				case 4:
					return;
				default:
					System.out.println(ConsoleClass.YELLOW + "enter vaild:");
				}
			}

		} else {
			System.out.println(ConsoleClass.RED + "invalid pin");
		}
	}

	public static void main(String[] args) {

		Operations atm = new Operations();
		Scanner sc = new Scanner(System.in);

		boolean start = true;

		System.out.println(ConsoleClass.BLUE + "start the process");
		while (start) {
			System.out.println("1.adminLogin\n" + "2.userLogin\n" + "3.exit");
			System.out.println("choose ch:");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				atm.login();
				break;
			case 2:
				atm.userLogin("1234");
				break;
			case 3:
				start = false;
				System.out.println("exit sucess");
			default:
				System.out.println("enter the valid ch");
			}

		}

	}
	}
