package com.core.oracle.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDataBaseEx {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		
		// jdbc -- java.sql  and java.sqlx --jdbc
		
		// all are interface in jdbc only one class DriverManager class reamining all iterface.
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system","sunshine");
		//curd
		
		System.out.println("=============Connected the DB successfully==============");
		
		String sql="create table customerOne (cid int, cname varchar(40), address varchar(60))";
		
		// 3 types -- Statement (create table - direct), prepareStatement(sql queries ?--place holder ), CallableStater(Store Procedure)
		
		
		Statement stmt=con.createStatement();
		
		stmt.execute(sql);
		System.out.println("executed table in the DB, go to Db check the table ");
		
		

	}

}
