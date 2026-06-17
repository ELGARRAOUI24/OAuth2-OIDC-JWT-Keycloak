package ma.iibdcc.orderservice.repository;

import ma.iibdcc.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
