package pl.edu.vistula.Project2ArtemMatyrin.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.Project2ArtemMatyrin.product.domain.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
