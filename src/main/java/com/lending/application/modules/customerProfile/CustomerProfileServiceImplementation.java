package com.lending.application.modules.customerProfile;

import com.lending.application.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerProfileServiceImplementation implements CustomerProfileService {

	private final CustomersRepository customersRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public ApiResponse<CustomerProfileResponse> createCustomerProfile(CreateCustomerProfileRequest request) {
		if (customersRepository.existsByUserName(request.getUserName())) {
			return fail("Username already exists");
		}
		if (customersRepository.existsByEmail(request.getEmail())) {
			return fail("Email already exists");
		}

		CustomersEntity entity = new CustomersEntity();
		entity.setFirstName(request.getFirstName());
		entity.setLastName(request.getLastName());
		entity.setUserName(request.getUserName());
		entity.setEmail(request.getEmail());
		entity.setPassword(passwordEncoder.encode(request.getPassword()));
		entity.setIdentityNumber(request.getIdentityNumber());
		entity.setPhoneNumber(request.getPhoneNumber());
		entity.setLoanLimit(request.getLoanLimit());
		entity.setPreferredChannel("EMAIL");

		return ok("Customer profile created", toResponse(customersRepository.save(entity)));
	}

	@Override
	public ApiResponse<CustomerProfileResponse> updateCustomerProfile(UpdateCustomerProfileRequest request) {
		return customersRepository.findById(request.getId())
				.map(entity -> {
					if (request.getPhoneNumber() != null) {
						entity.setPhoneNumber(request.getPhoneNumber());
					}
					if (request.getEmail() != null) {
						entity.setEmail(request.getEmail());
					}
					if (request.getLoanLimit() != null) {
						entity.setLoanLimit(request.getLoanLimit());
					}
					return ok("Customer profile updated", toResponse(customersRepository.save(entity)));
				})
				.orElseGet(() -> fail("Customer not found"));
	}

	@Override
	public ApiResponse<CustomerProfileResponse> deleteCustomerProfile(Long id) {
		return customersRepository.findById(id)
				.map(entity -> {
					customersRepository.delete(entity);
					return ok("Customer profile deleted", toResponse(entity));
				})
				.orElseGet(() -> fail("Customer not found"));
	}

	@Override
	public ApiResponse<CustomerProfileResponse> getCustomerProfile(Long id) {
		return customersRepository.findById(id)
				.map(entity -> ok("Customer profile found", toResponse(entity)))
				.orElseGet(() -> fail("Customer not found"));
	}

	@Override
	public ApiResponse<List<CustomerProfileResponse>> listCustomerProfiles() {
		List<CustomerProfileResponse> data = customersRepository.findAll().stream().map(this::toResponse).toList();
		ApiResponse<List<CustomerProfileResponse>> response = new ApiResponse<>();
		response.setStatus(true);
		response.setMessage("Customer profiles found");
		response.setData(data);
		return response;
	}

	private CustomerProfileResponse toResponse(CustomersEntity entity) {
		return CustomerProfileResponse.builder()
				.id(entity.getId())
				.firstName(entity.getFirstName())
				.lastName(entity.getLastName())
				.userName(entity.getUserName())
				.email(entity.getEmail())
				.identityNumber(entity.getIdentityNumber())
				.phoneNumber(entity.getPhoneNumber())
				.loanLimit(entity.getLoanLimit())
				.build();
	}

	private ApiResponse<CustomerProfileResponse> ok(String message, CustomerProfileResponse payload) {
		ApiResponse<CustomerProfileResponse> response = new ApiResponse<>();
		response.setStatus(true);
		response.setMessage(message);
		response.setData(payload);
		return response;
	}

	private ApiResponse<CustomerProfileResponse> fail(String message) {
		ApiResponse<CustomerProfileResponse> response = new ApiResponse<>();
		response.setStatus(false);
		response.setMessage(message);
		response.setData(null);
		return response;
	}
}
