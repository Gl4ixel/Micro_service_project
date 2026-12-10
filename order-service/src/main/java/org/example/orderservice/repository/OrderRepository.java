
package org.example.orderservice.repository;

import org.example.orderservice.entity.order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<order, Long> {

    List<order> findByCustomerId(Long customerId);

}
