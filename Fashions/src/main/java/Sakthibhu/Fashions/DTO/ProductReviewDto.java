package Sakthibhu.Fashions.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto {
	@NotNull(message = "must ")
	private Long id;
	public Long getId() {
		return id;
	}
	public ProductReviewDto() {
		super();
	}
	public ProductReviewDto(Long productid, String comment, Double rating) {
		super();
		this.id = productid;
		this.comment = comment;
		this.rating = rating;
	}
	public void setId(Long productid) {
		this.id = productid;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	@NotBlank(message = "must ")
	private String comment;
	@NotNull(message = "must ")
	private Double rating;

}
