package com.lending.application.modules.customerProfile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialHistoryRepository extends JpaRepository<FinancialHistoryEntity, Long> {
	java.util.List<FinancialHistoryEntity> findByCustomerId(Long customerId);
	java.util.Optional<FinancialHistoryEntity> findTopByLoanIdOrderByIdDesc(Long loanId);
}
