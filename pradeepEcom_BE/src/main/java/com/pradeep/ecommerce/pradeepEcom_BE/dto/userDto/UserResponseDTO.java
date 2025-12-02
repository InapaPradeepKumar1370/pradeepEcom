package com.pradeep.ecommerce.pradeepEcom_BE.dto.userDto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;


import java.time.LocalDateTime;

@Data
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    @Enumerated(EnumType.STRING)
    private String role;
    private LocalDateTime createdAt;
}
