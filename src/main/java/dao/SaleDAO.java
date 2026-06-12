package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SaleDAO {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	// Total Purchase Cost
	public float getTotalPurchaseCost() {

		float purchaseCost = 0;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select sum(item_price * item_quantity) from purchase_main");

			rs = pstmt.executeQuery();

			if (rs.next()) {

				purchaseCost = rs.getFloat(1);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return purchaseCost;
	}

	// Total Revenue
	public float getTotalRevenue() {

		float revenue = 0;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select sum(total_amount) from orders where order_status='Delivered'");

			rs = pstmt.executeQuery();

			if (rs.next()) {

				revenue = rs.getFloat(1);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return revenue;
	}
}