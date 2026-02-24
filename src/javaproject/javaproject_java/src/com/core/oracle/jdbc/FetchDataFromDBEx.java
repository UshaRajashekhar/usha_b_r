package com.core.oracle.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchDataFromDBEx {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "sunshine");
		System.out.println("=============Connected the DB successfully==============");
		
		String selectQuery="select * from customer";
		 
		  Statement stmt=con.createStatement();
		  
		  ResultSet rs=stmt.executeQuery(selectQuery);
		  
		  ResultSetMetaData rsmd=rs.getMetaData();
		  
		  System.out.println(rsmd.getColumnName(1)); // cid  -first column in the table
		  System.out.println(rsmd.getColumnName(2)); // cname  -second column in the table
		  System.out.println(rsmd.getColumnName(3)); // address  -3rd column in the table
		  //System.out.println(rsmd.getColumnName(4)); // RTE  -No column in the table
		  while(rs.next())	{
			  System.out.println(rs.getInt("cid"));
			  System.out.println(rs.getString("cname"));
			  System.out.println(rs.getString("address"));
		  }
		  System.out.println("successfully fetch the data from Databases.");
		  
		  rs.close();
		  stmt.close();
		  con.close();

	}

}
