package com.core.oracle.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentClass {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","sunshine");
		System.out.println("Connected Successfully");
		Statement st=con.createStatement();
		//String  insert="insert into emp1 values(333,'priya')";
		//int i=st.executeUpdate(insert);
		System.out.println("values inserted successfully...");
		//String update="update emp1 set eid=111 where eid=1";
		//int u=st.executeUpdate(update);
		System.out.println("value updated");
		String sql="insert into emp1 values(? , ?)";
		PreparedStatement ps= con.prepareStatement(sql);
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter eid");
		int eid=sc.nextInt();
		System.out.println("enter ename");
		String ename=sc.next();
		ps.setInt(1, eid);
		ps.setString(2, ename);
		int s=ps.executeUpdate();
		System.out.println("values inserted");
		ps.close();
		*/
		/*String delete="delete emp1 where eid=444";
		int d=st.executeUpdate(delete);
		System.out.println("value deleted");
		*/
		String update="update emp1 set ename='shyamala' where eid=222";
				int u=st.executeUpdate(update);
	}

}
