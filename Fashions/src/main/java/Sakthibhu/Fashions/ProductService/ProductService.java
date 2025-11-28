package Sakthibhu.Fashions.ProductService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import Sakthibhu.Fashions.DTO.ProductDto;
import Sakthibhu.Fashions.DTO.ProductImagedto;
import Sakthibhu.Fashions.DTO.ProductReviewDto;
import Sakthibhu.Fashions.Entity.ProductEntity;
import Sakthibhu.Fashions.Entity.ReviewEntity;
import Sakthibhu.Fashions.ProductRepository.ProductRepository;
import Sakthibhu.Fashions.ProductRepository.ProductRevieRepo;
import Sakthibhu.Fashions.ProductSpecfication.ProductSpecification;

@Service
public class ProductService {

@Autowired
    private ProductRepository repo;
@Autowired
private ProductRevieRepo reviewrepo;

    public Map<String, Object> getallproducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductEntity> product = repo.findAll(pageable);
   List<ProductDto> productdto    =   product.stream().map(this::converToDto).collect(Collectors.toList());
        Map<String, Object> response = new HashMap<>();
        response.put("products", productdto);
        response.put("total", product.getTotalElements());

        return response;
    }
    
    public ProductDto converToDto(ProductEntity productentity) {
    	
    	ProductDto dto=new ProductDto();
    	dto.setId(productentity.getId());
    	dto.setName(productentity.getName());
    	dto.setCategory(productentity.getCategory());
    	dto.setDescription(productentity.getDescription());
    	dto.setPrice(productentity.getPrice());
    	dto.setRating(productentity.getRating());
    	dto.setSeller(productentity.getSeller());
    	dto.setStock(productentity.getStock());
    	
       
    	    List<ProductReviewDto> reviewsdto=productentity.getReviews().stream().map(review->{
    	ProductReviewDto reviewdto=new ProductReviewDto();
    	reviewdto.setId(review.getId());
    	reviewdto.setComment(review.getComments());
    	reviewdto.setRating(review.getRating());
    	return reviewdto;
    	}).collect(Collectors.toList());
    	
    	dto.setReviews(reviewsdto);
    	
    	List<ProductImagedto> imagedtos=productentity.getImages().stream().map(image->{
    		ProductImagedto imagedto=new ProductImagedto(image.getPublicid());
    		return imagedto;
    	}).collect(Collectors.toList());
    	dto.setImages(imagedtos);
    	return dto;
    }
    
    
    public ProductEntity getbyid(Long id){
    	return repo.findById(id).orElseThrow(()->new RuntimeException("not found"));
    }
    
    public List<ProductDto> getbysearch(String category,
            Double minprice,
            Double maxprice,
            String keyword,
            Double rating) {

Specification<ProductEntity> spec = Specification
.where(ProductSpecification.hasCategory(category))
.and(ProductSpecification.hasPriceFilter(minprice, maxprice))
.and(ProductSpecification.hasKeyword(keyword));

if (rating != null) {
spec = spec.and(ProductSpecification.hasRating(rating));
}

return repo.findAll(spec)
.stream()
.map(this::converToDto)   // convert ENTITY → DTO
.collect(Collectors.toList());
}


	public void addreview(ProductReviewDto reviewdto) {
		           
	ProductEntity product=	repo.findById(reviewdto.getId()).orElseThrow(()->new RuntimeException("id not found"));
	ReviewEntity review=new ReviewEntity();
	review.setComments(reviewdto.getComment());
	review.setRating(reviewdto.getRating());
	review.setProduct(product);;
	
	reviewrepo.save(review);
		
	}
    
    
}
