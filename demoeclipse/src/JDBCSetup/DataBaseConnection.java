package JDBCSetup;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
public class DataBaseConnection {
	public static void main(String [] args) throws ClassNotFoundException, SQLException {
		
		//1.Load the clasees
		//2. create the drivermanager
		//3.create the statement
		//4. create the resultset
		//5close connections
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/prdata","root","Madhav@24");
		Statement st=con.createStatement();
		String str="select * from value";
		ResultSet ss= st.executeQuery(str);
		System.out.println("----------------------------------------------------");
		
		while(ss.next()) {
			System.out.println(
			ss.getInt("id") + " " +
			ss.getString("ename") + " "+
			ss.getInt("age")+ " "+
			ss.getString("adress"));
			System.out.println("-----------------------------------------------");
		}
		
		
		

	}

}
