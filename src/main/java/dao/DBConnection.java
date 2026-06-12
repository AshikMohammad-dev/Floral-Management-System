package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String URL = "jdbc:mysql://localhost:3306/jasmine_business_db";
	static final String USER = "root";
	static final String PASS_WORD = "root";
	static Connection conn = null;

	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(URL, USER, PASS_WORD);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;

	}

}
