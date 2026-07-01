package com.lending.application.modules.product;

import com.lending.application.ApiResponse;

import java.util.List;

public interface ProductService {
    ApiResponse<LoanProductResponse> createProduct(CreateLoanProductRequest request);
    ApiResponse<LoanProductResponse> getProduct(Long id);
    ApiResponse<List<LoanProductResponse>> listProducts();
}

