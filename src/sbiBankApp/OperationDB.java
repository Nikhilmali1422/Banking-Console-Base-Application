package sbiBankApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class OperationDB {
	Connection cn = DBConnection.getConnection();
	Scanner sc =new Scanner(System.in);
	String accountnumber;
	PreparedStatement ps ;
	
	public boolean registerUser() throws SQLException {

	    String name = "";
	    String email = "";
	    String contact = "";
	    String address = "";
	    double amount = 0;
	    String accountnumber = "";
		
	    //Name
		while(true) {
			System.out.println("Enter Name: ");
			name = sc.nextLine();
			
			if(Validation.isValidName(name)) {
				break;
			} else {
				System.out.println("Invalid Name! Please Enter Valid Name!");
			}
		}
		
		//Email
		while(true) {
			System.out.println("Enter Email: ");
			email = sc.nextLine();
			
			if(Validation.isValidEmail(email)) {
				break;
			}
			else {
				System.out.println("Invalid Email! Please Enter Valid Email!");
			}
		}
		
		
		while(true) {
			System.out.println("Enter Contact: ");
			contact = sc.nextLine();
			
			if(Validation.isValidContact(contact)) {
				break;
			} else {
				System.out.println("Invalid Contact! Please Enter Valid Contact!");
			}
		}
		
		
		while(true) {
			System.out.println("Enter Address: ");
			address = sc.nextLine();
			
			if(Validation.isValidAddress(address)) {
				break;
			} else {
				System.out.println("Invalid Address! Please Enter Valid Address!");
			}
		}
		
		
		while(true) {
			System.out.println("Enter Amount: ");
			amount = sc.nextDouble();
			sc.nextLine();
			
			if(Validation.isValidAmount(amount)) {
				break;
			} else {
				System.out.println("Invalid Amount! Please Enter Valid Amount!");
			}
		}
		
		while(true) {
			System.out.println("Enter Account Number(10 Digit): ");
			accountnumber = sc.nextLine();
			
			if(Validation.isValidAccountNumber(accountnumber)) {
				break;
			} else {
				System.out.println("Invalid Account Number! Please Enter Valid Account Number!");
			}
		}
		
		
		PreparedStatement checkexist = cn.prepareStatement("select * from bank where email = ?");
		checkexist.setString(1, email);
		ResultSet rs = checkexist.executeQuery();
		
		if(rs.next()) {
			return false;
		}
		
		PreparedStatement ps = cn.prepareStatement("insert into bank(accountnumber, name, email, contact, address, amount) values(?,?,?,?,?,?)");
		ps.setString(1, accountnumber);
		ps.setString(2, name);
		ps.setString(3, email);
		ps.setString(4, contact);
		ps.setString(5, address);
		ps.setDouble(6, amount);
		
		int i = ps.executeUpdate();
		System.out.println("Registration Successfully!");

		return i>0;

	}

	

	public void depositeAmount()  {
		
		try {
			String accountnumber;
			double amount=0;
			
			while(true) {
				System.out.println("Enter Account Number(10 Digit): ");
				accountnumber = sc.nextLine();
				
				if(Validation.isValidAccountNumber(accountnumber)) {
					break;
				} else {
					System.out.println("Invalid Account Number! Please Enter Valid Account Number!");
				}
			}
			
//			System.out.println("Enter Account Number: ");
//			int accountnumber = sc.nextInt();
			while(true) {
				System.out.println("Enter Amount For Deposite: ");
				amount = sc.nextDouble();
				sc.nextLine();
				
				if(Validation.isValidAmount(amount)) {
					break;
				} else {
					System.out.println("Invalid Amount! Please Enter Valid Amount!");
				}
			}
			
			
			String dps = "update bank set amount = amount + ? where accountnumber = ?";
			PreparedStatement ps = cn.prepareStatement(dps);
			
			ps.setDouble(1, amount);
			ps.setString(2, accountnumber);
			
			int upd = ps.executeUpdate();
			if(upd > 0) {
				System.out.println("Amount Deposited Succesfully!");
			}
			else {
				System.out.println("Account Not Found!");
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
	}
		
		public void withdrawAmount() {
			double withdrawamount;
			try {
				
				while(true) {
					System.out.println("Enter Account Number(10 Digit): ");
					accountnumber = sc.nextLine();
					
					if(Validation.isValidAccountNumber(accountnumber)) {
						break;
					} else {
						System.out.println("Invalid Account Number! Please Enter Valid Account Number!");
					}
				}
				
				while(true) {
					System.out.println("Enter Amount For Withdraw: ");
					withdrawamount = sc.nextDouble();
					sc.nextLine();
					
					if(Validation.isValidAmount(withdrawamount)) {
						break;
					} else {
						System.out.println("Invalid Amount! Please Enter Valid Amount!");
					}
				}
				
				String withdr1 = "select amount from bank where accountnumber = ?";
				PreparedStatement ps = cn.prepareStatement(withdr1);
				ps.setString(1, accountnumber);
				
				ResultSet rs = ps.executeQuery();
				
				if(rs.next()) {
					double amount = rs.getDouble("amount");
					
					if(amount >= withdrawamount) {
						String withdr2 = "update bank set amount = amount - ? where accountnumber = ?";
						PreparedStatement ps2 = cn.prepareStatement(withdr2);
						ps2.setDouble(1, withdrawamount);
						ps2.setString(2, accountnumber);
						
						ps2.executeUpdate();
						System.out.println("Withdrawal Successfully!");
					}
					else {
						System.out.println("Insufficient Balance!");
					}
				
				}
				else {
					System.out.println("Account Not Found!");
			}
		}
			catch(Exception e) {
				System.out.println(e);
			}
		
	}
		
		
		public void checkBalance() {
			try {
				while(true) {
					System.out.println("Enter Account Number(10 Digit): ");
					accountnumber = sc.nextLine();
					
					if(Validation.isValidAccountNumber(accountnumber)) {
						break;
					} else {
						System.out.println("Invalid Account Number! Please Enter Valid Account Number!");
					}
				}
				
				String check = "select name , amount from bank where accountnumber = ?";
				PreparedStatement ps = cn.prepareStatement(check);
				ps.setString(1, accountnumber);
				ResultSet rs = ps.executeQuery();
				
				if(rs.next()) {
					System.out.println("Name: "+rs.getString("name"));
					System.out.println("Balance: "+rs.getDouble("amount"));
				} else {
					System.out.println("Account Not Found!");
				}
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
		
		public void update() throws SQLException {
			String clname;
			while(true) {
				System.out.println("Enter New Email Column Name For Update: ");
				clname = sc.nextLine();
				
				if(Validation.isValidName(clname)) {
					break;
				} else {
					System.out.println("Invalid Name! Please Enter Valid Name!");
				}
			}
			
			
			String upd = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'bank' AND COLUMN_NAME = ?";
			ps = cn.prepareStatement(upd);
			ps.setString(1, "email");
			
			ResultSet rs = ps.executeQuery();
			if(!rs.next()) {
				System.out.println("Column email does'n exist! cannot rename.");
				return;
			}
			
			String sql = "ALTER TABLE bank CHANGE COLUMN email " + clname + " VARCHAR(255)";
			ps = cn.prepareStatement(sql);
//			ps.setString(1, clname);
			ps.executeUpdate();
			System.out.println("Column Rename successfully!.");
		}
		
		public void delete() throws SQLException {
			while(true) {
				System.out.println("Enter Account Number(10 Digit): ");
				accountnumber = sc.nextLine();
				
				if(Validation.isValidAccountNumber(accountnumber)) {
					break;
				} else {
					System.out.println("Invalid Account Number! Please Enter Valid Account Number!");
				}
			}
			
//			String dlt = "delete from bank where accountnumber = ?";
//			ps = cn.prepareStatement(dlt);
//			ps.setString(1, accountnumber);
//			ResultSet rs = ps.executeQuery();
//			if(rs.next()) {
//				System.out.println("Account Deleted Successfully!");
//			} else {
//				System.out.println("Account not found!");
//			}
			
			String checkQuery = "select * from bank where accountnumber = ?";
			ps = cn.prepareStatement(checkQuery);
			ps.setString(1, accountnumber);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
			    // Account exists → delete it
			    String deleteQuery = "DELETE FROM bank WHERE accountnumber = ?";
			    PreparedStatement psDelete = cn.prepareStatement(deleteQuery);
			    psDelete.setString(1, accountnumber);

			    psDelete.executeUpdate();
			    System.out.println("Account Deleted Successfully!");
			} else {
			    System.out.println("Account not found!");
			}
			
		}
		
		
		
		
}
