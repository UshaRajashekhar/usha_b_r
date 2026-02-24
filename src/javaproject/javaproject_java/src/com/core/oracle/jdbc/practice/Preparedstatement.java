package com.core.oracle.jdbc.practice;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class Preparedstatement {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		String sql="insert into emp1 values(? , ?)";
		PreparedStatement p=con.prepareStatement(sql);
		CallableStatement c=con.prepareCall("storProc");
		Scanner sc=new Scanner(System.in);
		System.out.println("eneter  employee id name");
		int id=sc.nextInt();
		System.out.println("enter employee  name");
		String name=sc.next();	
		p.setInt(1,id);
		p.setString(2, name);
		
		int i=p.executeUpdate();
		System.out.println("inserted successfully ");
		p.close();
		con.close();
	}

}
