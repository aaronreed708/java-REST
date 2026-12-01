package com.example.demo_rest.order.domain;

import com.example.demo_rest.exceptions.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Get the order associated with the given orderId
     * @param orderId the unique order identifier
     * @return the order associated with the given identifier
     */
    @GetMapping("{id}")
    public Order findOrderById(@PathVariable("id") UUID orderId) {
        return this.orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found: "+orderId));
    }

    /**
     * Get the current list of orders, regardless of status
     * @return an iterable of the orders
     */
    @GetMapping
    public Iterable<Order> findAllOrders() {
        return this.orderRepository.findAll();
    }

    /**
     * Store the given order as a new entry in the Orders DB
     * @param order The order to store
     * @return the newly created order
     */
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return this.orderRepository.save(order);
    }

    /**
     * Delete the order associated with the given orderId
     * @param orderId the unique order identifier
     */
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable("id") UUID orderId) {
        this.orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found: "+orderId));
        this.orderRepository.deleteById(orderId);
        return ResponseEntity.ok("Order successfully deleted");
    }

}
