package Sakthibhu.Fashions.ProductService;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import Sakthibhu.Fashions.DTO.CreateRequestOrder;
import Sakthibhu.Fashions.DTO.OrderItemDto;
import Sakthibhu.Fashions.Entity.OrderItems;
import Sakthibhu.Fashions.Entity.Orders;
import Sakthibhu.Fashions.Entity.ProductEntity;
import Sakthibhu.Fashions.ProductRepository.OrderRepo;
import Sakthibhu.Fashions.ProductRepository.ProductRepository;

@Service
public class orderService {
	@Autowired
	private ProductRepository repo;
	@Autowired
	private OrderRepo orderrepo;
	
	
	
	public Orders createorder(CreateRequestOrder orderrequest) {

	    if(orderrequest.getOrderitems() == null || orderrequest.getOrderitems().isEmpty()) {
	        throw new RuntimeException("Order items cannot be empty!");
	    }

	    Orders orders = new Orders();
	    orders.setStatus("pending");

	    double totalitems_amount = 0;

	    for (OrderItemDto items : orderrequest.getOrderitems()) {

	        OrderItems orderItemEntity = new OrderItems();
	        orderItemEntity.setName(items.getName());
	        orderItemEntity.setPrice(items.getPrice());
	        orderItemEntity.setImage(items.getImage());
	        orderItemEntity.setQuantity(items.getQuantity());

	        ProductEntity product = repo.findById(items.getProductid())
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        orderItemEntity.setProduct(product);

	        totalitems_amount += items.getPrice() * items.getQuantity();

	        orders.getOrderitems().add(orderItemEntity);
	    }

	    orders.setTotalitemsAmount(totalitems_amount);

	    double tax = 10;
	    orders.setTaxAmount(tax);
	    orders.setTotalAmount(totalitems_amount + tax);
orders.setOrderno(UUID.randomUUID().toString());
	    orderrepo.save(orders);
	    return orders;
	}
	
public Orders getorder(String orderid) {
	return orderrepo.findByorderno(orderid).orElseThrow(()->new RuntimeException("not found"));
}


}
