package com.core.oracle.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcConnection {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection c=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		System.out.println("db Connected Successfully");
		//String sql="create table emp1(eid int,ename varchar(20) )";
		String sql= "insert into emp1 values(1111,'eone')";
		String value="insert into emp1 values(333,'ethree')";
		String delete="delete from emp1 where eid=333";
		String selectQuery="select * from emp1";
		
				Statement st=c.createStatement();
		ResultSet r=st.executeQuery(selectQuery);
		while(r.next()) {
			System.out.println(r.getInt("eid"));
			System.out.println(r.getString("ename"));
		}
		
		int i=st.executeUpdate(delete);
		System.out.println("insert the data into the DB Successfully::"+i);
		st.close();
		c.close();
	}

}
