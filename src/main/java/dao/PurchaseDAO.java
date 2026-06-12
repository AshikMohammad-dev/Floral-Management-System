package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Purchase;

public class PurchaseDAO {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	// INSERT
	public boolean insertPurchase(Purchase purchase) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement(
					"insert into purchase_main(purchase_date,purchase_platform,item_name,item_price,item_quantity) values(?,?,?,?,?)");

			pstmt.setString(1, purchase.getPurchaseDate());
			pstmt.setString(2, purchase.getPurchasePlatform());
			pstmt.setString(3, purchase.getItemName());
			pstmt.setFloat(4, purchase.getItemPrice());
			pstmt.setInt(5, purchase.getItemQuantity());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}

	// VIEW
	public List<Purchase> getAllPurchases() {

		List<Purchase> purchaseList = new ArrayList<Purchase>();

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select * from purchase_main");

			rs = pstmt.executeQuery();

			while (rs.next()) {

				Purchase purchase = new Purchase();

				purchase.setPurchaseId(rs.getInt(1));
				purchase.setPurchaseDate(rs.getString(2));
				purchase.setPurchasePlatform(rs.getString(3));
				purchase.setItemName(rs.getString(4));
				purchase.setItemPrice(rs.getFloat(5));
				purchase.setItemQuantity(rs.getInt(6));

				purchaseList.add(purchase);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return purchaseList;
	}

	// UPDATE
	public boolean updatePurchase(Purchase purchase) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement(
					"update purchase_main set purchase_date=?, purchase_platform=?, item_name=?, item_price=?, item_quantity=? where purchase_id=?");

			pstmt.setString(1, purchase.getPurchaseDate());
			pstmt.setString(2, purchase.getPurchasePlatform());
			pstmt.setString(3, purchase.getItemName());
			pstmt.setFloat(4, purchase.getItemPrice());
			pstmt.setInt(5, purchase.getItemQuantity());
			pstmt.setInt(6, purchase.getPurchaseId());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}

	// DELETE
	public boolean deletePurchase(Purchase purchase) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("delete from purchase_main where purchase_id=?");

			pstmt.setInt(1, purchase.getPurchaseId());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}
}