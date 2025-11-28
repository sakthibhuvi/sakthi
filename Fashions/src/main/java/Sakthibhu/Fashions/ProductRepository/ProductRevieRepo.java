package Sakthibhu.Fashions.ProductRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import Sakthibhu.Fashions.DTO.ProductReviewDto;
import Sakthibhu.Fashions.Entity.ReviewEntity;

public interface ProductRevieRepo extends JpaRepository<ReviewEntity, Long>{

}
