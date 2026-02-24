package com.core.oracle.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementEx {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		Class.forName("oracle.jdbc.driver.OracleDriver");//class loader/loading
		
		Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "sunshine"); // getConnection is conating 3 parameters 1, URL, 2.Username, 3.pwd of the databases
		
		System.out.println("The DB is connected....");
      
		//dynamic values coming from UI. 
		String sqlQuery="insert into customer values(?, ?, ?)"; // ?- place holder of the position.
		PreparedStatement pstmt=con.prepareStatement(sqlQuery);
		CallableStatement ctmt= con.prepareCall("storProc"); //calling for Store procedure no return type vs function RT will be there
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Customer Id: ");
		int cid=sc.nextInt();
		System.out.println("Enter Customer Name: ");
		String cname=sc.next();
		System.out.println("Enter Customer Address: ");
		String address=sc.next();
		
		
		pstmt.setInt(1, cid);
		pstmt.setString(2, cname);
		pstmt.setString(3, address);
		
		int i=pstmt.executeUpdate();
		System.out.println("==========insert the data in the DB successfully.============");
		
		
		pstmt.close();
		
		con.close();
	}

}
