package Sakthibhu.Fashions.ProductController;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Sakthibhu.Fashions.DTO.ProductDto;
import Sakthibhu.Fashions.Entity.ProductEntity;
import Sakthibhu.Fashions.ProductService.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
	private ProductService productservice;
	
	@GetMapping
	public Map<String, Object> getallproducts(@RequestParam(defaultValue =" 0") int page ,@RequestParam (defaultValue ="5") int size){
		return productservice.getallproducts(page, size);
		
	}
	
	@GetMapping("/{id}")
	public ProductEntity getbyid(@PathVariable Long id) {
		
		return productservice.getbyid(id);
	}
	
	@GetMapping("/search")
	public List<ProductDto> search(
	        @RequestParam(required = false) String category,
	        @RequestParam(required = false) Double min,
	        @RequestParam(required = false) Double max,
	        @RequestParam(required = false) String keyword,
	        @RequestParam(required = false) Double rating) {

	    return productservice.getbysearch(category, min, max, keyword, rating);
	}
			

}
