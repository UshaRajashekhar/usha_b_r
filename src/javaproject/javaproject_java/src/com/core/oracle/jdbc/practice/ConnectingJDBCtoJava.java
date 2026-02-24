package com.core.oracle.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectingJDBCtoJava {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		System.out.println("Database connected successfully....");
		//String sql="create table college(regno int , sname varchar(20),saddress varchar(30))";
		Statement stmt=con.createStatement();
		//stmt.execute(sql);
		System.out.println("table created ...");
		//String insertvalues="insert into college values(111,'ajay','banglore')";
		
		//int s=stmt.executeUpdate(insertvalues);
		System.out.println("values inserted successfully");
		String delete="delete college where regno=111";
		String select="select * from college";
		ResultSet rs=stmt.executeQuery(select);
		while(rs.next()) {
			System.out.println(rs.getInt("regno"));
			System.out.println(rs.getString("sname"));
			System.out.println(rs.getString("saddress"));
		}
		
		
		
		
	}

}
