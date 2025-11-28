package Sakthibhu.Fashions.ProductRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import Sakthibhu.Fashions.Entity.Orders;

public interface OrderRepo extends JpaRepository<Orders, Long>{

	Optional<Orders>findByorderno(String orderid);
}
