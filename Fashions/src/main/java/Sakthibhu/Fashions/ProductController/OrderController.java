package Sakthibhu.Fashions.ProductController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Sakthibhu.Fashions.DTO.CreateRequestOrder;
import Sakthibhu.Fashions.Entity.Orders;
import Sakthibhu.Fashions.ProductService.orderService;

@RestController
@RequestMapping("api/orders")
public class OrderController {
	@Autowired
	private orderService orderservice;
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody CreateRequestOrder orderRequest){
		Orders orders=orderservice.createorder(orderRequest);
		return ResponseEntity.ok().body(orders);
	}
	
	@GetMapping("/{orderno}")
	public ResponseEntity<?> getorder(@PathVariable String orderno){
		Orders orders=orderservice.getorder(orderno);
		return ResponseEntity.ok().body(orders);
	}


}