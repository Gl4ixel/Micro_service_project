
package org.example.productservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.productservice.entity.product;
import org.example.productservice.service.ProductService;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final Environment environment;

    // Ajouter un produit
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public product createProduct(@Valid @RequestBody product product) {
        return productService.createProduct(product);
    }

    // Récupérer tous les produits
    @GetMapping
    public List<product> getAllProducts() {
        return productService.findAll();
    }

    // Récupérer un produit par son ID
    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Modifier un produit
    @PutMapping("/{id}")
    public product updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody product product) {
        return productService.updateProduct(id, product);
    }

    // Modifier la quantité en stock
    @PutMapping("/{id}/quantity")
    public product updateProductQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        return productService.updateProductQuantity(id, quantity);
    }

    // Supprimer un produit
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProductById(@PathVariable Long id) {
        productService.deleteProductById(id);
    }

    // Identifier l'instance qui traite la requête
    @GetMapping("/instance")
    public String getInstance() {
        return "Product Service - Port : "
                + environment.getProperty("server.port");
    }
}
