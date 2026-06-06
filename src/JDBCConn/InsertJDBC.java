package JDBCConn;

import java.sql.*;
import java.util.Scanner;

public class InsertJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/sitj2";
		String username="root";
		String password="pass@123";
		
		try {
			Connection con= DriverManager.getConnection(url, username, password);
			
			System.out.println("Enter the emp ID");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the emp name");
			String name=sc.nextLine();
			
			System.out.println("Enter the emp salary");
			Double salary=sc.nextDouble();
			
			String query="Insert into emp values(?,?,?)";
			
			PreparedStatement ps =con.prepareStatement(query);
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setDouble(3, salary);
			
			int row=ps.executeUpdate();
			
			if(row>0) {
				System.out.println("Inerted..");
			}
			else {
				System.out.println("Invalid");
			}
			ps.close();
			sc.close();
			con.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
