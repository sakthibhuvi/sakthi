package Sakthibhu.Fashions.DTO;

import Sakthibhu.Fashions.Entity.ProductEntity;

public class OrderItemDto {
	
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Long getProductid() {
		return productid;
	}
	public void setProductid(Long productid) {
		this.productid = productid;
	}
	private Integer quantity;
	String image;
	Double price;
	private Long productid;
	public void setProduct(ProductEntity product) {
		// TODO Auto-generated method stub
		
	}

}
