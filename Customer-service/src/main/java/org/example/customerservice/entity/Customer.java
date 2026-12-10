
package org.example.customerservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter @Setter
@NoArgsConstructor //getter et setter automatique de lombok

@Entity //indique que c est une enitite jpa
@Table(name = "customers") // indique que c est une table sql
public class Customer {

    @Id // cle primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // indique a sql de generer un id unique
    private Long id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Email
    @NotBlank
    @Column(unique = true)
    private String email;

    private String phone;

    private String address;
}
