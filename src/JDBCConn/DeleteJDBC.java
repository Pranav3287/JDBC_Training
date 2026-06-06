package JDBCConn;

import java.sql.*;
import java.sql.DriverManager;
import java.util.Scanner;

public class DeleteJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/sitj2";
		String username="root";
		String password="pass@123";
		try {
			Connection con=DriverManager.getConnection(url, username, password);
			
			String qurey="delete from emp where id=102";
			
			Statement st=con.createStatement();
			
			int row=st.executeUpdate(qurey);
			
			if(row>0) {
				System.out.println("Row deleted...");
			}else {
				System.out.println("Invaild");
			}
			st.close();
			con.close();
			sc.close();
			
		}catch(Exception e) {
			e.getStackTrace();
		}
	}

}
