package jdbc_test;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmpCRUD {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("load and register");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/adv_test?user=root&&password=root");
                    

            System.out.println("Connection Established");

            while (true) {

                System.out.println("1.INSERT"+" 2.UPDATE"+" 3.FIND"+" 4.DELETE"+" 5.FIND ALL"+" 6.EXIT");
                System.out.print("Enter Choice: ");

                int ch = sc.nextInt();

                if (ch == 1) { // Insert the data into table

                    PreparedStatement ps = con.prepareStatement("INSERT INTO emp VALUES(?,?,?,?,?,?,?,?)");
                            

                    System.out.print("ID: ");
                    ps.setInt(1, sc.nextInt());

                    System.out.print("Name: ");
                    ps.setString(2, sc.next());

                    System.out.print("Salary: ");
                    ps.setDouble(3, sc.nextDouble());

                    System.out.print("Address: ");
                    ps.setString(4, sc.next());

                    System.out.print("Contact: ");
                    ps.setString(5, sc.next());

                    System.out.print("Mail: ");
                    ps.setString(6, sc.next());

                    System.out.print("Password: ");
                    ps.setString(7, sc.next());

                    System.out.print("Location: ");
                    ps.setString(8, sc.next());

                    ps.executeUpdate();
                    System.out.println("inserted Successfully");
                }

                else if (ch == 2) { // UPDATE the table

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

                else if (ch == 3) { // FIND single emp according to user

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

                else if (ch == 4) { // DELETE according user

                    PreparedStatement ps = con.prepareStatement("DELETE FROM emp WHERE eid=?");
                            
                    System.out.print("Enter ID: ");
                    ps.setInt(1, sc.nextInt());

                    int i = ps.executeUpdate();

                    if (i > 0)
                        System.out.println("deleted");
                    else
                        System.out.println("employee Not Found");
                }

                else if (ch == 5) { // FIND ALL all the emp from the table

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM emp");

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                    	System.out.println("ID: " + rs.getInt(1)+", Name: " + rs.getString(2)+ ", Salary: " + rs.getDouble(3)+
                    			", Address: " + rs.getString(4)+", Contact: " + rs.getString(5)+", Mail: " + rs.getString(6)+
                    			 ", Password: " + rs.getString(7) +", Location: " + rs.getString(8));
                    	
                    }
                }

                else if (ch == 6) { // EXIT 
                    System.out.println("Program Closed");
                    con.close();
                    break;   
                }

                else {
                    System.out.println("invalid");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
            e.printStackTrace();
        }
    } 
}
                    	        
                    	        
                    	       
                    	       
      	     