
package org.example.productservice.service;

import lombok.RequiredArgsConstructor;
import org.example.productservice.entity.product;
import org.example.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public product createProduct(product product) {
        return productRepository.save(product);
    }

    public List<product> findAll() {
        return productRepository.findAll();
    }

    public product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Produit introuvable avec l'identifiant : " + id
                ));
    }

    public product updateProduct(Long id, product updatedProduct) {

        product existingProduct = getProductById(id);

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setDescription(updatedProduct.getDescription());

        return productRepository.save(existingProduct);
    }
    public product updateProductQuantity(Long id, Integer quantity) {

        product existingProduct = getProductById(id);

        if (quantity < 0) {
            throw new RuntimeException("La quantité ne peut pas être négative");
        }

        existingProduct.setQuantity(quantity);

        return productRepository.save(existingProduct);
    }
    public void deleteProductById(Long id) {
        product product = getProductById(id);
        productRepository.deleteById(id);
    }
}
