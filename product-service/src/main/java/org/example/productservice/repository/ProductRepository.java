package org.example.productservice.repository;
import org.example.productservice.entity.product;
import org.springframework.data.jpa.repository.JpaRepository

        ;
public interface ProductRepository extends JpaRepository<product, Long> {
}
