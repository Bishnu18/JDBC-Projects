package jdbc_test;

import java.sql.*;
import java.util.Scanner;

public class RoleBasedOperation {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/adv_test?user=root&password=root");

            while (true) {

            	System.out.println("1. Admin Login\n" +  "2. User Login\n" +  "3. Exit");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        adminLogin(con);
                        break;

                    case 2:
                        userLoginMenu(con);
                        break;

                    case 3:
                        System.out.println("Program Closed");
                        con.close();
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN LOGIN =================
    public static void adminLogin(Connection con) throws Exception {

        System.out.print("Enter Admin Mail: ");
        String mail = sc.next();

        System.out.print("Enter Password: ");
        String pwd = sc.next();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM emp WHERE mail=? AND pwd=?");

        ps.setString(1, mail);
        ps.setString(2, pwd);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Admin Login Successful");
            adminMenu(con);
        } else {
            System.out.println("Invalid Credentials");
        }
    }

    // ================= ADMIN MENU =================
    public static void adminMenu(Connection con) throws Exception {

        while (true) {

        	System.out.println( "1. Add New User\n" +  "2. Find User\n" +  "3. Update User\n" + 
        	                    "4. Delete User\n" +  "5. Fetch All\n" +"6. Exit");       	              	              	              	              	      
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    createAccount(con);
                    break;

                case 2:
                    findUser(con);
                    break;

                case 3:
                    updateUser(con);
                    break;

                case 4:
                    deleteUser(con);
                    break;

                case 5:
                    fetchAll(con);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // ================= USER MENU =================
    public static void userLoginMenu(Connection con) throws Exception {

        while (true) {

        	System.out.println("1. Create Account\n" +  "2. Login\n" +  "3. Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    createAccount(con);
                    break;

                case 2:
                    userLogin(con);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // ================= USER LOGIN =================
    public static void userLogin(Connection con) throws Exception {

        System.out.print("Enter Mail: ");
        String mail = sc.next();

        System.out.print("Enter Password: ");
        String pwd = sc.next();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM emp WHERE mail=? AND pwd=?");

        ps.setString(1, mail);
        ps.setString(2, pwd);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int userId = rs.getInt("eid");
            System.out.println("Login Successful");
            userMenu(con, userId);
        } else {
            System.out.println("Invalid Credentials");
        }
    }

    // ================= USER AFTER LOGIN =================
    public static void userMenu(Connection con, int userId) throws Exception {

        while (true) {

        	System.out.println("1. Update Salary\n" +  "2. Find My Data\n" + 
        	          "3. Edit My Details\n" +  "4. Delete My Account\n" +  "5. Exit");
        	                     	              	               	             	              
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    PreparedStatement ps1 = con.prepareStatement(
                            "UPDATE emp SET esal=? WHERE eid=?");
                    System.out.print("New Salary: ");
                    ps1.setDouble(1, sc.nextDouble());
                    ps1.setInt(2, userId);
                    ps1.executeUpdate();
                    System.out.println("Updated Successfully");
                    break;

                case 2:
                    PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM emp WHERE eid=?");
                    ps2.setInt(1, userId);
                    ResultSet rs = ps2.executeQuery();
                    if (rs.next()) {
                        System.out.println("ID: " + rs.getInt(1) +
                                ", Name: " + rs.getString(2) +
                                ", Salary: " + rs.getDouble(3) +
                                ", Address: " + rs.getString(4) +
                                ", Contact: " + rs.getString(5) +
                                ", Mail: " + rs.getString(6) +
                                ", Location: " + rs.getString(8));
                    }
                    break;

                case 3:
                    PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE emp SET ename=?, eaddress=?, econtact=?, loc=? WHERE eid=?");
                    System.out.print("New Name: ");
                    ps3.setString(1, sc.next());
                    System.out.print("New Address: ");
                    ps3.setString(2, sc.next());
                    System.out.print("New Contact: ");
                    ps3.setString(3, sc.next());
                    System.out.print("New Location: ");
                    ps3.setString(4, sc.next());
                    ps3.setInt(5, userId);
                    ps3.executeUpdate();
                    System.out.println("Details Updated");
                    break;

                case 4:
                    PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM emp WHERE eid=?");
                    ps4.setInt(1, userId);
                    ps4.executeUpdate();
                    System.out.println("Account Deleted");
                    return;

                case 5:
                    return;

                default:
                    System.out.println("Invalid");
            }
        }
    }

    // ================= COMMON METHODS =================
    public static void createAccount(Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO emp VALUES(?,?,?,?,?,?,?,?)");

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
        System.out.println("Account Created");
    }

    public static void findUser(Connection con) throws Exception {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM emp WHERE eid=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println("Found: " + rs.getString("ename"));
        } else {
            System.out.println("Not Found");
        }
    }

    public static void updateUser(Connection con) throws Exception {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("UPDATE emp SET esal=? WHERE eid=?");
        System.out.print("New Salary: ");
        ps.setDouble(1, sc.nextDouble());
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Updated");
    }

    public static void deleteUser(Connection con) throws Exception {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("DELETE FROM emp WHERE eid=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Deleted");
    }

    public static void fetchAll(Connection con) throws Exception {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM emp");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getDouble(3));
        }
    }
}