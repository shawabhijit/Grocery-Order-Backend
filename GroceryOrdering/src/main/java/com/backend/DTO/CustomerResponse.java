package com.backend.DTO;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CustomerResponse {
    private String name;
    private String email;
    private String address;
    private String phone;
}
