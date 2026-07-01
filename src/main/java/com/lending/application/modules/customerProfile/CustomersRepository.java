package com.lending.application.modules.customerProfile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomersRepository extends JpaRepository<CustomersEntity, Long> {
	Optional<CustomersEntity> findByUserName(String userName);
	boolean existsByUserName(String userName);
	boolean existsByEmail(String email);
}
