package com.core.oracle.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertTableEx {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {

		Class.forName("oracle.jdbc.driver.OracleDriver");

		// jdbc -- java.sql and java.sqlx --jdbc

		// all are interface in jdbc only one class DriverManager class reamining all
		// iterface.
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "sunshine");
		// curd

		System.out.println("=============Connected the DB successfully==============");

		// String insertQuery="insert into customer values(222, 'cotwo', 'Hyderbad')";
		// String updateQuery="update customer set cname='siri' where cid=222";
		String deleteQuery = "delete from customer where cid=111";

		Statement stmt = con.createStatement();

		// int i=stmt.executeUpdate(updateQuery);
		// int i=stmt.executeUpdate(insertQuery);

		int i = stmt.executeUpdate(deleteQuery); // executeUpdate() is avai;able fpr DML commans insert, update,
													// deletereturn type integer.
		// executeQuery() only SQL (select ) qury only - fetch the dat from the DB. How
		// many rws will be ther in the DB.

		System.out.println("insert/update the data into the DB, Pls check it." + i);

		stmt.close();
		con.close();

	}

}
