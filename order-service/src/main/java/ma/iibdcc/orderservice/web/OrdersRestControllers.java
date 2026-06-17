package ma.iibdcc.orderservice.web;

import ma.iibdcc.orderservice.entities.Order;
import ma.iibdcc.orderservice.repository.OrderRepository;
import ma.iibdcc.orderservice.restclients.inventoryRestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrdersRestControllers {
    private OrderRepository orderRepository;
    private inventoryRestClient inventoryClient;

    public OrdersRestControllers(OrderRepository orderRepository, inventoryRestClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        List<Order> orders = orderRepository.findAll();
        orders.forEach(o->{
            o.getProducts().forEach(p->{
                p.setProduct(inventoryClient.findProductById(p.getProductId()));
            });
        });
        return orders;
    }

    @GetMapping("/orders/{id}")
    public Order findOrderById(@PathVariable String id) {
        Order order = orderRepository.findById(id).get();
        order.getProducts().forEach(p->{
            p.setProduct(inventoryClient.findProductById(p.getProductId()));
        });
        return order;
    }
}
