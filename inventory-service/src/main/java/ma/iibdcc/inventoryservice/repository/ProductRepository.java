package ma.iibdcc.inventoryservice.repository;

import ma.iibdcc.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
