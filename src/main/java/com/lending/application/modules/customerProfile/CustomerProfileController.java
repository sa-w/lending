package com.lending.application.modules.customerProfile;

import com.lending.application.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer Profile")
@SecurityRequirement(name = "bearerAuth")
public class CustomerProfileController {

	private final CustomerProfileService customerProfileService;

    public CustomerProfileController(CustomerProfileService customerProfileService) {
        this.customerProfileService = customerProfileService;
    }

    @PostMapping
	public ApiResponse<CustomerProfileResponse> createCustomer(@Valid @RequestBody CreateCustomerProfileRequest request) {
		return customerProfileService.createCustomerProfile(request);
	}

	@PutMapping
	public ApiResponse<CustomerProfileResponse> updateCustomer(@Valid @RequestBody UpdateCustomerProfileRequest request) {
		return customerProfileService.updateCustomerProfile(request);
	}

	@DeleteMapping("/{id}")
	public ApiResponse<CustomerProfileResponse> deleteCustomer(@PathVariable Long id) {
		return customerProfileService.deleteCustomerProfile(id);
	}

	@GetMapping("/{id}")
	public ApiResponse<CustomerProfileResponse> getCustomer(@PathVariable Long id) {
		return customerProfileService.getCustomerProfile(id);
	}

	@GetMapping
	public ApiResponse<java.util.List<CustomerProfileResponse>> listCustomers() {
		return customerProfileService.listCustomerProfiles();
	}

}
