package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Orders;

public class OrderDAO {

	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	// INSERT
	public boolean insertOrder(Orders order) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement(
					"insert into orders(customer_name,order_date,delivery_date,order_item_quantity,total_amount,order_status,rate_per_kg) values(?,?,?,?,?,?,?)");

			pstmt.setString(1, order.getCustomerName());
			pstmt.setString(2, order.getOrderDate());
			pstmt.setString(3, order.getDeliveryDate());
			pstmt.setInt(4, order.getOrderItemQuantity());
			pstmt.setFloat(5, order.getTotalAmount());
			pstmt.setString(6, order.getOrderStatus());
			pstmt.setFloat(7, order.getRatePerKg());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}

	// VIEW
	public List<Orders> getAllOrders() {

		List<Orders> orderList = new ArrayList<Orders>();

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("select * from orders");

			rs = pstmt.executeQuery();

			while (rs.next()) {

				Orders order = new Orders();

				order.setOrderId(rs.getInt("order_id"));
				order.setCustomerName(rs.getString("customer_name"));
				order.setOrderDate(rs.getString("order_date"));
				order.setDeliveryDate(rs.getString("delivery_date"));
				order.setOrderItemQuantity(rs.getInt("order_item_quantity"));
				order.setTotalAmount(rs.getFloat("total_amount"));
				order.setOrderStatus(rs.getString("order_status"));
				order.setRatePerKg(rs.getFloat("rate_per_kg"));

				orderList.add(order);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return orderList;
	}

	// UPDATE
	public boolean updateOrder(Orders order) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement(
					"update orders set customer_name=?, order_date=?, delivery_date=?, order_item_quantity=?, total_amount=?, order_status=?, rate_per_kg=? where order_id=?");

			pstmt.setString(1, order.getCustomerName());
			pstmt.setString(2, order.getOrderDate());
			pstmt.setString(3, order.getDeliveryDate());
			pstmt.setInt(4, order.getOrderItemQuantity());
			pstmt.setFloat(5, order.getTotalAmount());
			pstmt.setString(6, order.getOrderStatus());
			pstmt.setFloat(7, order.getRatePerKg());
			pstmt.setInt(8, order.getOrderId());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}

	// DELETE
	public boolean deleteOrder(Orders order) {

		boolean flag = false;

		try {

			conn = DBConnection.getConnection();

			pstmt = conn.prepareStatement("delete from orders where order_id=?");

			pstmt.setInt(1, order.getOrderId());

			pstmt.executeUpdate();

			flag = true;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return flag;
	}
}