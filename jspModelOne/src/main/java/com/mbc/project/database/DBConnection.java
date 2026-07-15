package com.mbc.project.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//언제든 호출
public class DBConnection {

	public static void initConnection() {
		try { // 오류 잡는게 없으면 에러가 남
			Class.forName("org.postgresql.Driver");

			System.out.println("Driver Loading Success");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("Driver Loading fall~");
			// e.printStackTrace();
		}
	}

	public static Connection getConnection() {

		Connection conn = null;

		try {
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234"); 
																																																																																			// password
			System.out.println("PostgreSQL Connection Success");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;

	}

}
