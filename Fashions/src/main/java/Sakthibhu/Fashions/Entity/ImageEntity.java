package Sakthibhu.Fashions.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Images")
public class ImageEntity {
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	public ImageEntity() {
		super();
	}

	public ImageEntity(Long id, String publicid, String url) {
		super();
		this.id = id;
		this.publicid = publicid;
		this.url = url;
	}

	@ManyToOne
	@JoinColumn(name ="Product_id")
	
	private ProductEntity product;
	public ImageEntity(String url, ProductEntity productEntity) {
		this.url= "/upload"+ url;
		this.publicid=url;
		this.product=product;
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPublicid() {
		return publicid;
	}

	public void setPublicid(String publicid) {
		this.publicid = publicid;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	private String publicid;
	
	private String url;

}
