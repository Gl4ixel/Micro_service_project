
package org.example.orderservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.orderservice.dto.CreateOrderRequest;
import org.example.orderservice.entity.order;
import org.example.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Créer une commande
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public order createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    // Récupérer toutes les commandes
    @GetMapping
    public List<order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Récupérer une commande par son ID
    @GetMapping("/{id}")
    public order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // Récupérer les commandes d'un client
    @GetMapping("/customer/{customerId}")
    public List<order> getOrdersByCustomerId(
            @PathVariable Long customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    // Supprimer une commande
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}
