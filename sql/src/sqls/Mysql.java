package sqls;
import java.sql.*;
public class Mysql{
public static void main(String[] args) throws SQLException{
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");	
		}
		catch(Exception e){
			System.out.println(e.toString());
		}
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb","root","");
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery("Select * from books");
		while (rs.next()){
			System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3));
			
		}
	}
}