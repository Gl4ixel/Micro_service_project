
package org.example.orderservice.service;

import lombok.RequiredArgsConstructor;
import org.example.orderservice.client.CustomerClient;
import org.example.orderservice.client.ProductClient;
import org.example.orderservice.dto.CreateOrderRequest;
import org.example.orderservice.dto.OrderItemRequest;
import org.example.orderservice.dto.ProductResponse;
import org.example.orderservice.entity.order;
import org.example.orderservice.entity.OrderItem;
import org.example.orderservice.entity.OrderStatus;
import org.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;

    public order createOrder(CreateOrderRequest request) {

        // 1. Vérifier que le client existe
        customerClient.getCustomerById(request.getCustomerId());

        order order = new order();
        order.setCustomerId(request.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setTotalAmount(BigDecimal.ZERO);

        BigDecimal total = BigDecimal.ZERO;

        // Conserver les produits et leurs quantités initiales
        List<ProductResponse> products = new ArrayList<>();
        List<Integer> requestedQuantities = new ArrayList<>();

        // 2. Vérifier les produits et calculer le montant
        for (OrderItemRequest itemRequest : request.getItems()) {

            ProductResponse product =
                    productClient.getProductById(itemRequest.getProductId());

            if (product.getQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException(
                        "Stock insuffisant pour le produit : " + product.getName()
                );
            }

            products.add(product);
            requestedQuantities.add(itemRequest.getQuantity());

            BigDecimal itemTotal = product.getPrice().multiply(
                    BigDecimal.valueOf(itemRequest.getQuantity())
            );

            total = total.add(itemTotal);

            // Préparer la ligne de commande
            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(product.getPrice());
            item.setOrder(order);

            order.getItems().add(item);
        }

        order.setTotalAmount(total);

        // 3. Mettre à jour les stocks
        List<ProductResponse> updatedProducts = new ArrayList<>();

        try {
            for (int i = 0; i < products.size(); i++) {

                ProductResponse product = products.get(i);
                int requested = requestedQuantities.get(i);

                ProductResponse updated =
                        productClient.updateProductQuantity(
                                product.getId(),
                                product.getQuantity() - requested
                        );

                updatedProducts.add(updated);
            }

        } catch (Exception exception) {

            // Tenter de restaurer les stocks déjà modifiés
            for (int i = updatedProducts.size() - 1; i >= 0; i--) {
                try {
                    ProductResponse updated = updatedProducts.get(i);
                    ProductResponse original = products.get(i);

                    productClient.updateProductQuantity(
                            updated.getId(),
                            original.getQuantity()
                    );

                } catch (Exception compensationException) {
                    exception.addSuppressed(compensationException);
                }
            }

            throw new RuntimeException(
                    "Impossible de traiter la commande. Vérifiez les stocks.",
                    exception
            );
        }

        // 4. Confirmer et enregistrer la commande
        order.setStatus(OrderStatus.CONFIRMED);

        return orderRepository.save(order);
    }

    public List<order> getAllOrders() {
        return orderRepository.findAll();
    }

    public order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Commande introuvable avec l'identifiant : " + id
                ));
    }

    public List<order> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public void deleteOrder(Long id) {
        order order = getOrderById(id);
        orderRepository.delete(order);
    }
}
