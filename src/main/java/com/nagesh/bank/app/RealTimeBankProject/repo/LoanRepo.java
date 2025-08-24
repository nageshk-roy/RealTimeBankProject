package com.nagesh.bank.app.RealTimeBankProject.repo;

import com.nagesh.bank.app.RealTimeBankProject.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepo extends JpaRepository<Loan,Long> {
}
