package Sakthibhu.Fashions.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItems {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private Integer quantity;
	public OrderItems() {
		super();
	}

	public OrderItems(Long id, String name, Integer quantity, String image, Double price, ProductEntity product) {
		super();
		this.id = id;
		this.name = name;
		this.quantity = quantity;
		this.image = image;
		this.price = price;
		this.product = product;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public ProductEntity getProduct() {
		return product;
	}



	private String image;
	private Double price;
	
	@ManyToOne
	@JoinColumn(name = "order_id")
	private ProductEntity product;
	public void setProduct(ProductEntity product2) {
		// TODO Auto-generated method stub
		
	}
}
