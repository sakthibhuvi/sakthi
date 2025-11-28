package Sakthibhu.Fashions.ProductController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Sakthibhu.Fashions.DTO.ProductReviewDto;
import Sakthibhu.Fashions.ProductService.ProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/products/review")
public class ProductReviewController {
	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<?> addreview(@RequestBody @Valid ProductReviewDto reviewDto){
		productService.addreview(reviewDto);
		return ResponseEntity.status(HttpStatus.CREATED).body("revieweadded");
		
	}

}
