package model;

public class Product {
	private int productId;
	private String productDate;
	private int productQuantity;
	private float productSalePrice;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductDate() {
		return productDate;
	}

	public void setProductDate(String productDate) {
		this.productDate = productDate;
	}

	public int getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(int productQuantity) {
		this.productQuantity = productQuantity;
	}

	public float getProductSalePrice() {
		return productSalePrice;
	}

	public void setProductSalePrice(float productSalePrice) {
		this.productSalePrice = productSalePrice;
	}

}
