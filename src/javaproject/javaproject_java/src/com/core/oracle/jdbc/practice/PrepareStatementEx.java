package com.core.oracle.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class PrepareStatementEx {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		System.out.println("Database Connected Successfully.......");
		String sql="select * from college";
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(sql);
		ResultSetMetaData rsmd=rs.getMetaData();
		
		System.out.println(rsmd.getColumnName(1)); // cid  -first column in the table
		  System.out.println(rsmd.getColumnName(2)); // cname  -second column in the table
		  System.out.println(rsmd.getColumnName(3));
			
		
		
		
	}

}
