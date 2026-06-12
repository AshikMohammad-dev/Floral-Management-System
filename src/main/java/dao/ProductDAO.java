package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Product;

public class ProductDAO {
	Connection conn = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

//	======================================== INSERT PRODUCTS =====================================================
	public boolean insertProduct(Product product) {
		boolean saveFlag = false;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(
					"insert into product(product_date, product_quantity, product_saleprice) values(?,?,?)");

			pstmt.setString(1, product.getProductDate());
			pstmt.setInt(2, product.getProductQuantity());
			pstmt.setFloat(3, product.getProductSalePrice());

			pstmt.executeUpdate();

			saveFlag = true;
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		return saveFlag;
	}

//	========================================= VIEW PRODUCTS ========================================================
	public List<Product> getAllProducts() {
		List<Product> productList = new ArrayList<Product>();
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement("select * from product");

			rs = pstmt.executeQuery();

			while (rs.next()) {
				Product product = new Product();
				product.setProductId(rs.getInt(1));
				product.setProductDate(rs.getString(2));
				product.setProductQuantity(rs.getInt(3));
				product.setProductSalePrice(rs.getFloat(4));

				productList.add(product);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return productList;

	}
//	========================================= UPDATE PRODUCTS ========================================================

	public boolean updateProduct(Product product) {
		boolean updateFlag= false;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(
					"update product set product_date =?, product_quantity=?, product_saleprice=? where product_id=? ");
			
			pstmt.setString(1, product.getProductDate());
			pstmt.setInt(2, product.getProductQuantity());
			pstmt.setFloat(3, product.getProductSalePrice());
			pstmt.setInt(4, product.getProductId());
			
			pstmt.executeUpdate();
			updateFlag = true;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return updateFlag;
	}

//	========================================= DELETE PRODUCTS ========================================================
	public boolean deleteProduct(Product product) {
		boolean deleteFlag = false;
		try {

			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement("delete  from product where product_id = ?");

			pstmt.setInt(1, product.getProductId());
			pstmt.executeUpdate();

			deleteFlag = true;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return deleteFlag;
	}

}
