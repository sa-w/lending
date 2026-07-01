package com.lending.application.modules.customerProfile;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerProfileResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String userName;
	private String email;
	private String identityNumber;
	private String phoneNumber;
	private Double loanLimit;
}
