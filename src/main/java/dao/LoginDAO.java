package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Login;

public class LoginDAO {
	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

//	====================================================================================================
	public String checkLogin(Login login) {
		String userName = null;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement("select * from login where username = ? and password = ?");

			pstmt.setString(1, login.getUsername());
			pstmt.setString(2, login.getPassword());

			rs = pstmt.executeQuery();

			while (rs.next()) {
				userName = rs.getString("username");
			}

		} catch (SQLException ex) {
			ex.printStackTrace();

		}
		return userName;
	}

}
