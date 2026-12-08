package com.dsa.repository;
import com.dsa.model.LoanProduct;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LoanProductRepository extends JpaRepository<LoanProduct, Integer> {}
