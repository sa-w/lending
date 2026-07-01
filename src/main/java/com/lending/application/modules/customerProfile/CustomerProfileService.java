package com.lending.application.modules.customerProfile;

import com.lending.application.ApiResponse;

public interface CustomerProfileService {

    ApiResponse<CustomerProfileResponse> createCustomerProfile(CreateCustomerProfileRequest createCustomerProfileRequest);
    ApiResponse<CustomerProfileResponse> updateCustomerProfile(UpdateCustomerProfileRequest updateCustomerProfileRequest);
    ApiResponse<CustomerProfileResponse> deleteCustomerProfile(Long id);
    ApiResponse<CustomerProfileResponse> getCustomerProfile(Long id);
    ApiResponse<java.util.List<CustomerProfileResponse>> listCustomerProfiles();

}
