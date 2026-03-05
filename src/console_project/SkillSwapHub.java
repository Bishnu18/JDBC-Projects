package console_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SkillSwapHub {
	
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		 try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/skillswap_db",
	                    "root",
	                    "root");
    	                   

	            while(true){

	                System.out.println("""
	                ===== SkillSwap Hub =====
	                1 Register
	                2 Login
	                3 Exit
	                """);

	                int choice = sc.nextInt();
	                switch(choice){

                    case 1:
                        register(con);
                        break;

                    case 2:
                        login(con);
                        break;

                    case 3:
                        System.out.println("Program Closed");
                        con.close();
                        return;
                }
            }

        } catch(Exception e){
            e.printStackTrace();
        }

		
	}

	private static void login(Connection con) throws SQLException {
		 System.out.print("Email: ");
	        String email = sc.next();

	        System.out.print("Password: ");
	        String pwd = sc.next();
	        
	        PreparedStatement ps = con.prepareStatement(
	                "SELECT * FROM users WHERE email=? AND password=?");
	        ps.setString(1,email);
	        ps.setString(2,pwd);
	        
	        ResultSet rs = ps.executeQuery();
	        
	        if(rs.next()){
	            System.out.println("Login Successful");
	            userMenu(con,email);
	        }else{
	            System.out.println("Invalid Credentials");
	        }
		
		
	}

	private static void userMenu(Connection con, String email) throws SQLException {
		while(true) {
			System.out.println("""
		            ===== USER PANEL =====
		            1 View Profile
		            2 Update Profile
		            3 Search Users By Skill
		            4 Delete Account
		            5 Logout
		            """);
			 int ch = sc.nextInt();
			 
			  switch(ch) {
			  case 1:
                  PreparedStatement ps1 = con.prepareStatement(
                          "SELECT * FROM users WHERE email=?");

                  ps1.setString(1,email);

                  ResultSet rs = ps1.executeQuery();

                  while(rs.next()){
                      System.out.println(
                              rs.getString("name")+" | "+
                              rs.getString("skill")+" | "+
                              rs.getInt("experience")+" years");
                  }
                  break;
                  
			  case 2:
				    PreparedStatement psUpdate = con.prepareStatement(
				            "UPDATE users SET name=?, skill=?, experience=?, location=? WHERE email=?");

				    System.out.print("New Name: ");
				    psUpdate.setString(1, sc.next());

				    System.out.print("New Skill: ");
				    psUpdate.setString(2, sc.next());

				    System.out.print("New Experience: ");
				    psUpdate.setInt(3, sc.nextInt());

				    System.out.print("New Location: ");
				    psUpdate.setString(4, sc.next());

				    psUpdate.setString(5, email);

				    int rows = psUpdate.executeUpdate();

				    if(rows > 0){
				        System.out.println("Profile Updated Successfully");
				    } else {
				        System.out.println("Update Failed");
				    }

				    break;
				    
			  case 3:
                  System.out.print("Enter Skill: ");
                  String skill = sc.next();

                  PreparedStatement ps2 = con.prepareStatement(
                          "SELECT name,location FROM users WHERE skill=?");

                  ps2.setString(1,skill);

                  ResultSet r = ps2.executeQuery();

                  while(r.next()){
                      System.out.println(
                              r.getString("name")+" - "+r.getString("location"));
                  }
                  break;
                  
			  case 4:
                  PreparedStatement ps3 = con.prepareStatement(
                          "DELETE FROM users WHERE email=?");

                  ps3.setString(1,email);

                  ps3.executeUpdate();

                  System.out.println("Account Deleted");
                  return;
                  
			  case 5:
                  return;

			  }
		}
		
	}

	private static void register(Connection con) throws SQLException {
		 PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO users(name,email,password,skill,experience,location) VALUES(?,?,?,?,?,?)");
		 System.out.print("Name: ");
	        ps.setString(1, sc.next());

	        System.out.print("Email: ");
	        ps.setString(2, sc.next());

	        System.out.print("Password: ");
	        ps.setString(3, sc.next());

	        System.out.print("Skill: ");
	        ps.setString(4, sc.next());

	        System.out.print("Experience: ");
	        ps.setInt(5, sc.nextInt());

	        System.out.print("Location: ");
	        ps.setString(6, sc.next());

	        ps.executeUpdate();
	        
	        System.out.println("Registration Successful");

		
	}

}
