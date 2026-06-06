package JDBCConn;

import java.sql.Connection;
import java.sql.*;

public class RetriveJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/sitj2";
		String username="root";
		String password="pass@123";
		try {
		Connection con =DriverManager.getConnection(url, username, password);
		
		String qurey="Select * from emp";
		
		Statement st=con.createStatement();
		
		ResultSet re=st.executeQuery(qurey);
		
		while(re.next()) {
			
			int id=re.getInt("id");
			String name=re.getNString("name");
			Double salary=re.getDouble("salary");
			System.out.println("Emp id is:"+id);
			System.out.println("Emp name is:"+name);
			System.out.println("Emp salary is:"+salary);
			System.out.println();
		}
		
		re.close();
		st.close();
		con.close();
		
		}catch(Exception e) {
			e.getStackTrace();
		}

	}

}
