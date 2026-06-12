package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StockDAO {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	// Purchased Stock
	public int getStockQuantity(String itemName) {

		int quantity = 0;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select sum(item_quantity) from purchase_main where item_name=?");

			pstmt.setString(1, itemName);

			rs = pstmt.executeQuery();

			while (rs.next()) {

				quantity = rs.getInt(1);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return quantity;
	}

	// Delivered Quantity
	public int getDeliveredQuantity() {

		int qty = 0;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select sum(order_item_quantity) from orders where order_status='Delivered'");

			rs = pstmt.executeQuery();

			while (rs.next()) {

				qty = rs.getInt(1);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return qty;
	}
}