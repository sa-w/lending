package com.lending.application.modules.product;

import com.lending.application.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product")
@SecurityRequirement(name = "bearerAuth")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ApiResponse<LoanProductResponse> createProduct(@Valid @RequestBody CreateLoanProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping("/{id}")
    public ApiResponse<LoanProductResponse> getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }

    @GetMapping
    public ApiResponse<List<LoanProductResponse>> listProducts() {
        return productService.listProducts();
    }
}

