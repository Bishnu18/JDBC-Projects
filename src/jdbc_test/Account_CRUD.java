package jdbc_test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Account_CRUD {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/adv_test?user=root&&password=root");
			System.out.println("connection done");
			
			while(true) {
				System.out.println("-----MAIN CHOICE MENU-----");
				System.out.println("1. Create Account"+" 2. Login"+" 3. EXIT");
				
				int option=sc.nextInt();
				
				switch(option) {
				case 1: 
					createAccount(con,sc);
					break;
					
				case 2:
					boolean status=login(con,sc);
					if(status) {
						adminOpretion(con,sc);
					}
					break;
					
						case 3:
							System.out.println("closed resoures");
							con.close();
							return;
							
							default: System.err.println("invalid");
					
				}
			}
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}

	}
	
	// create account part
	public static void createAccount(Connection con, Scanner sc) throws SQLException {
		PreparedStatement ps=con.prepareStatement("insert into emp values(?,?,?,?,?,?,?,?)");
		
		System.out.println("eid :");
		ps.setInt(1, sc.nextInt());
		System.out.println("ename :");
		ps.setString(2, sc.next());
		System.out.println("esal :");
		ps.setDouble(3, sc.nextDouble());
		System.out.println("eaddress :");
		ps.setString(4, sc.next());
		System.out.println("econtact :");
		ps.setString(5, sc.next());
		System.out.println("mail :");
		ps.setString(6, sc.next());
		System.out.println("pwd :");
		ps.setString(7, sc.next());
		System.out.println("loc :");
		ps.setString(8, sc.next());
		
		ps.executeUpdate();
		
		System.out.println("Account created........");
		
		
	}
	//login part
    public static boolean login(Connection con, Scanner sc) throws Exception {
    	System.out.println("1. Login with OTP"+" 2. Login with email"+" 3. EXIT");
    	
    	int ch=sc.nextInt();
    	
    	switch(ch) {
    	case 1:
    		return loginContact(con,sc);
    	case 2:
    		return loginEmail(con,sc);
    	case 3:
    		return false;
    		default: System.out.println("invalid");
    		return false;
    		
    	}
		
		
	}
    // login with phone number
    public static boolean loginContact(Connection con, Scanner sc) throws SQLException {
    	System.out.println("enter contact n0 --> ");
    	String contact=sc.next();
    	
    	PreparedStatement ps=con.prepareStatement("SELECT * FROM emp WHERE econtact=?");
    	ps.setString(1, sc.next());
    	ResultSet rs=ps.executeQuery();
    	
    	if(rs.next()) {
    		int otp=(int) ((Math.random()*9999)+1000);
    		System.out.println("random otp :"+otp);
    		
    		System.out.println("enter userOTP =");
    		int userOTP=sc.nextInt();
    		
    		if(userOTP==otp) {
    			System.out.println("login succesull");
    			return true;
    		}else {
				System.out.println("wrong otp");
				return false;
			}
    	}
    	System.out.println("contact not found");
    	return false;
		
	}
    // login with mail
    public static boolean loginEmail(Connection con, Scanner sc) throws SQLException {
    	System.out.println("enter email  --> ");
    	String email=sc.next();
    	System.out.println("enter pwd  --> ");
    	String pwd=sc.next();
    	
    	PreparedStatement ps=con.prepareStatement("SELECT * FROM emp WHERE email=? AND password=?");
    	ps.setString(1, email);
    	ps.setString(2, pwd);
    	
    	ResultSet rs=ps.executeQuery();
    	
    	if(rs.next()) {
    		System.out.println("login succes");
    		return true;
    	}
    	
    	System.out.println("email not found");
    	return false;
	}
    public static void adminOpretion(Connection con, Scanner sc) throws SQLException {
    	while(true) {
    		 System.out.println("-----Crud operation-----");
    		 System.out.println(" 1.UPDATE"+" 2.FIND"+" 3.DELETE"+" 4.FIND ALL"+" 5.EXIT");
             System.out.print("Enter Choice: ");
             int ch=sc.nextInt();
             
             switch (ch) {

             case 1:
                 update(con, sc);
                 break;

             case 2:
                 find(con, sc);
                 break;

             case 3:
                 delete(con, sc);
                 break;

             case 4:
                 findAll(con);
                 break;

             case 5:
            	 System.out.println("exit");
                 return;
                 default:
                	 System.out.println("invalid");
    		
    	}
		
   	}
    
    
	

}
// find all
	private static void findAll(Connection con) throws SQLException {
		 PreparedStatement ps = con.prepareStatement("SELECT * FROM emp");
		  ResultSet rs = ps.executeQuery();

          while (rs.next()) {
          	System.out.println("ID: " + rs.getInt(1)+", Name: " + rs.getString(2)+ ", Salary: " + rs.getDouble(3)+
          			", Address: " + rs.getString(4)+", Contact: " + rs.getString(5)+", Mail: " + rs.getString(6)+
          			 ", Password: " + rs.getString(7) +", Location: " + rs.getString(8));
          	
          }
		
	}
	//delete

	private static void delete(Connection con, Scanner sc) throws SQLException {
		 PreparedStatement ps = con.prepareStatement("DELETE FROM emp WHERE eid=?");
         
         System.out.print("Enter ID: ");
         ps.setInt(1, sc.nextInt());

         int i = ps.executeUpdate();

         if (i > 0)
             System.out.println("deleted");
         else
             System.out.println("employee Not Found");
     }
		
		//find

	private static void find(Connection con, Scanner sc) throws SQLException {
		 PreparedStatement ps = con.prepareStatement("SELECT * FROM emp WHERE eid=?");
         
         System.out.print("Enter ID: ");
         ps.setInt(1, sc.nextInt());

         ResultSet rs = ps.executeQuery();

         if (rs.next()) {
         	System.out.println("ID: " + rs.getInt(1)+", Name: " + rs.getString(2)+ ", Salary: " + rs.getDouble(3)+
         			", Address: " + rs.getString(4)+", Contact: " + rs.getString(5)+", Mail: " + rs.getString(6)+
         			 ", Password: " + rs.getString(7) +",Location: " + rs.getString(8));
         } else {
             System.out.println("Employee Not Found!");
         }
		
		
	}
	//updaate

	private static void update(Connection con, Scanner sc) throws SQLException {
		 PreparedStatement ps = con.prepareStatement("UPDATE emp SET esal=? WHERE eid=?");
         
         System.out.print("Enter ID: ");
         int id = sc.nextInt();

         System.out.print("new Salary: ");
         double sal = sc.nextDouble();

         ps.setDouble(1, sal);
         ps.setInt(2, id);

         int money = ps.executeUpdate();

         if (money > 0)
             System.out.println("Updated successefully");
         else
             System.out.println("not successfull");
		
		
	}
}
