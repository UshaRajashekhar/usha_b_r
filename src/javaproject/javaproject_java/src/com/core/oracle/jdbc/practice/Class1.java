package com.core.oracle.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Class1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection cn= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		String createtable=("create table onebank(acnum int,name varchar(20))");
		String values="insert into onebank values(15203325,'aone')";
		Statement s=cn.createStatement();
		s.execute(createtable);
		int a=s.executeUpdate(values);
		System.out.println("Db connected Succesfully");
		System.out.println("values inserted successfully"+a);
		
		
		
		
	}

}
