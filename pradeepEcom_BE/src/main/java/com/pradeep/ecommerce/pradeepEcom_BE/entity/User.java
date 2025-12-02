package com.pradeep.ecommerce.pradeepEcom_BE.entity;

import com.pradeep.ecommerce.pradeepEcom_BE.enums.Roles;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User extends BasicAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private Roles role;
    private boolean enabled;

}
