package com.core.oracle.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatementEx {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		
Class.forName("oracle.jdbc.driver.OracleDriver");//class loader/loading
		
		Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "sunshine"); // getConnection is conating 3 parameters 1, URL, 2.Username, 3.pwd of the databases
		
		System.out.println("The DB is connected....");
		
		String sql= "{call my_proc(?,?)}";
		
	//	CallableStatement ctmt= con.prepareCall("{call my_proc(?,?)}");
		
		CallableStatement cstmt= con.prepareCall(sql);
		cstmt.setInt(1, 222);
		cstmt.registerOutParameter(2, Types.VARCHAR);
		
		cstmt.execute(); // store executed the out parameter name
		
		System.out.println("==========Store Proceduted called get the name ==============");
		
		   String name=cstmt.getString(2);
		System.out.println("Customer Name is :: "+name);//customer_name

	}

}
