package sbiBankApp;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class SbiBank {

	public static void main(String[] args) throws SQLException {
		Scanner sc = new Scanner(System.in);
		OperationDB odb = new OperationDB();
		Connection cn = DBConnection.getConnection();
		if(cn == null) {
			System.out.println("Connection Failes!");
			return;
		}
		
		while(true) {
			System.out.println("\n----------WELCOME TO SBI BANK----------");
			System.out.println("1. Register");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Check Balance");
			System.out.println("5. Update Column Name");
			System.out.println("6. Delete Account");
			System.out.println("7. Exit");
			System.out.println("Enter Your Choice: ");
			int ch = sc.nextInt();
			
			switch(ch) {
			case 1 :
				
				odb.registerUser(/*accountnumber, name, email, contact, address, amount*/);
				break;
			case 2 : odb.depositeAmount();
					break;
			
			case 3 : odb.withdrawAmount();
					break;
			
			case 4 : odb.checkBalance();
					break;
					
			case 5 : odb.update();
					break;
					
			case 6 : odb.delete();
					break;
					
			case 7 : System.out.println("Thank You !");
			
				try {
					cn.close();
				} 
				catch(Exception e) {
					System.out.println(e);
				}
				sc.close();
				return;
			default : System.out.println("Invalid Choice");
			}
			
		}
		
		

	}

}
