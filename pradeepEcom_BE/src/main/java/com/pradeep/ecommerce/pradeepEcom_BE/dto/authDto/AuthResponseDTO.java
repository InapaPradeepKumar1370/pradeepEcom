package com.pradeep.ecommerce.pradeepEcom_BE.dto.authDto;

import lombok.Data;

@Data
public class AuthResponseDTO {
    private String token;
    private Long userId;
    private String role;
}
