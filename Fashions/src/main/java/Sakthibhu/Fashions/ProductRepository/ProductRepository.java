package Sakthibhu.Fashions.ProductRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import Sakthibhu.Fashions.Entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long>,JpaSpecificationExecutor<ProductEntity>{

}
