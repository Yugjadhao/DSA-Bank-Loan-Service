
package com.dsa.repository;

import com.dsa.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Integer> {

    List<LoanApplication> findByApplicantNameContainingIgnoreCaseAndLoanTypeContainingIgnoreCase(
            String applicantName, String loanType
    );
}
