
package org.example.productservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor
@Entity
@Table
public class product {

        @Id
        @GeneratedValue (strategy = GenerationType.IDENTITY)
        private long id;

        @NotBlank
        @Column (nullable = false)
        private String name;

        private String  description;

        @NotNull
        @DecimalMin(value = "0.01")
        @Column(nullable = false)
        private BigDecimal price;

        @NotNull
        @PositiveOrZero
        @Column(nullable = false)
        private Integer quantity;
}
