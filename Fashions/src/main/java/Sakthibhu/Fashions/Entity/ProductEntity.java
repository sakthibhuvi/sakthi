package Sakthibhu.Fashions.Entity;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.annotation.Nullable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "Products")
public class ProductEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	
	
	@Column(nullable = false)
	@NotBlank(message = "name field must be there")
	private String name;
	

	public ProductEntity() {
		super();
	}


	public ProductEntity(Long id, @NotBlank(message = "name field must be there") String name,
			@NotBlank(message = "price field must be there") @PositiveOrZero(message = "price should be above zero") Double price,
			@NotBlank(message = "description field must be there") String description,String category ,Double rating,
			@NotBlank(message = "seller is must") String seller, @NotNull(message = "stock is must") Integer stock,List<String> images) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.description = description;
		this.category=category;
		this.rating = rating;
		this.seller = seller;
		Stock = stock;
		this.Images=images.stream().map(url->new ImageEntity(url,this)).collect(Collectors.toList());
	}


	@Column(nullable = false)
	@NotNull(message = "price field must be there")
	@PositiveOrZero(message ="price should be above zero")
	private Double price;
	
	
	@NotBlank(message = "description field must be there")
	 private String description;
	
	private String category;
	
	private Double rating;
	
	@NotBlank(message = "seller is must")
	private String seller;
	
	
	@NotNull(message = "stock is must")
	private Integer Stock;
	
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	@JoinColumn(name = "Product_id")
	private List<ImageEntity> Images;

	public List<ImageEntity> getImages() {
		return Images;
	}


	public void setImages(List<ImageEntity> images) {
		Images = images;
	}


	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	@JoinColumn(name = "Product_id")
	private List<ReviewEntity> Reviews;

	public List<ReviewEntity> getReviews() {
		return Reviews;
	}


	public void setReviews(List<ReviewEntity> reviews) {
		Reviews = reviews;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Double getPrice() {
		return price;
	}


	public void setPrice(Double price) {
		this.price = price;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public Double getRating() {
		return rating;
	}


	public void setRating(Double rating) {
		this.rating = rating;
	}


	public String getSeller() {
		return seller;
	}


	public void setSeller(String seller) {
		this.seller = seller;
	}


	public Integer getStock() {
		return Stock;
	}


	public void setStock(Integer stock) {
		Stock = stock;
	}

}
