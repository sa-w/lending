package com.lending.application.modules.customerProfile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCustomerProfileRequest {

    @NotNull
    private Long id;

    private String phoneNumber;
    private String email;
    private Double loanLimit;
}

