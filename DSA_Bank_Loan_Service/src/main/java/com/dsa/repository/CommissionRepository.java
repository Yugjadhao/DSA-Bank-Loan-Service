package com.dsa.repository;
import com.dsa.model.Commission;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CommissionRepository extends JpaRepository<Commission, Integer> {}
