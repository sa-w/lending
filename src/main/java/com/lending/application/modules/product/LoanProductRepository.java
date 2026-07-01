package com.lending.application.modules.product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanProductRepository extends JpaRepository<LoanProductEntity, Long> {
}

