package com.lending.application.modules.loanManagement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LoanRepository extends JpaRepository<LoanEntity, Long> {
    List<LoanEntity> findByCustomerId(Long customerId);
    List<LoanEntity> findByStateAndDueDateBefore(LoanState state, LocalDate date);
}

