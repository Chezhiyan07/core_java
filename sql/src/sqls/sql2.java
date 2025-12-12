package sqls;

import java.sql.*;
import java.util.Scanner;
public class sql2 {
public static void main(String[] args) throws Exception{
	
	Class.forName("com.mysql.cj.jdbc.Driver");	
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo1","root","");
	Scanner sc=new Scanner(System.in);
	int choice;
	do{
	System.out.println("/n Book Management Menu");
	System.out.println("1. insert book");
	System.out.println("2. view all books");
	System.out.println("3. update book");
	System.out.println("4. delete book");
	System.out.println("5. exit");
	choice=sc.nextInt();
	sc.nextLine();
	switch(choice)
	{
	case 1:
		System.out.println("enterv the book totle");
		String title=sc.next();
		PreparedStatement insertStmt= con.prepareStatement("Insert Into books(title)Value (?)");
		insertStmt.setString(1,title);
		insertStmt.executeUpdate();
		System.out.println("book inserted sucessfylly");
		break;
	case 2:
		Statement viewStmt=con.createStatement();
		ResultSet rs=viewStmt.executeQuery("Select * From books");
		System.out.println("book list");
		while(rs.next()) {
			System.out.println("id"+"\t"+rs.getInt(1)+"|title"+"\t"+rs.getString(2));
		}
		break;
	case 3:
		System.out.println("enter the book id to update");
		int updateid=sc.nextInt();
		sc.nextLine();
		System.out.println("enter the new title");
		String newTitle=sc.nextLine();
		PreparedStatement updateStmt=con.prepareStatement("Update books Set title=? Where id=?");
		updateStmt.setString(1,newTitle);
		updateStmt.setInt(2,updateid);
		int updated = updateStmt.executeUpdate();
		if(updated>0) {
			System.out.println("book updated");
		}else {
			System.out.println("book id not updated");
		}
		break;
	case 4:
		System.out.println("enter book id to delete");
		int deleteid =sc.nextInt();
		PreparedStatement deleteStmt=con.prepareStatement("Delete From books Where id=?");
		deleteStmt.setInt(1, deleteid);
		int deleted=deleteStmt.executeUpdate();
		if (deleted>0) {
		
			System.out.println("book deleted");
		}
		else {System.out.println("book id no deleted");
		
		}
		break;
	case 5:
		System.out.println("exiting");
		break;
	
	default:
		System.out.println("invalid");
	}
	}
	while(choice!=5);
	con.close();
	sc.close()	;	
	
}
}










