package com.lending.application.modules.product;

import com.lending.application.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService {

    private final LoanProductRepository loanProductRepository;

    @Override
    public ApiResponse<LoanProductResponse> createProduct(CreateLoanProductRequest request) {
        LoanProductEntity entity = new LoanProductEntity();
        entity.setName(request.getName());
        entity.setTenureValue(request.getTenureValue());
        entity.setTenureType(request.getTenureType());
        entity.setServiceFeeType(request.getServiceFeeType());
        entity.setServiceFeeValue(request.getServiceFeeValue());
        entity.setDailyFee(request.getDailyFee());
        entity.setLateFeeAmount(request.getLateFeeAmount());
        entity.setLateFeeTriggerDays(request.getLateFeeTriggerDays());

        LoanProductEntity saved = loanProductRepository.save(entity);
        return ok("Product created", toResponse(saved));
    }

    @Override
    public ApiResponse<LoanProductResponse> getProduct(Long id) {
        return loanProductRepository.findById(id)
                .map(entity -> ok("Product found", toResponse(entity)))
                .orElseGet(() -> fail("Product not found"));
    }

    @Override
    public ApiResponse<List<LoanProductResponse>> listProducts() {
        List<LoanProductResponse> data = loanProductRepository.findAll().stream().map(this::toResponse).toList();
        ApiResponse<List<LoanProductResponse>> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage("Products found");
        response.setData(data);
        return response;
    }

    private LoanProductResponse toResponse(LoanProductEntity entity) {
        return LoanProductResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .tenureValue(entity.getTenureValue())
                .tenureType(entity.getTenureType())
                .serviceFeeType(entity.getServiceFeeType())
                .serviceFeeValue(entity.getServiceFeeValue())
                .dailyFee(entity.getDailyFee())
                .lateFeeAmount(entity.getLateFeeAmount())
                .lateFeeTriggerDays(entity.getLateFeeTriggerDays())
                .build();
    }

    private ApiResponse<LoanProductResponse> ok(String message, LoanProductResponse payload) {
        ApiResponse<LoanProductResponse> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage(message);
        response.setData(payload);
        return response;
    }

    private ApiResponse<LoanProductResponse> fail(String message) {
        ApiResponse<LoanProductResponse> response = new ApiResponse<>();
        response.setStatus(false);
        response.setMessage(message);
        response.setData(null);
        return response;
    }
}

