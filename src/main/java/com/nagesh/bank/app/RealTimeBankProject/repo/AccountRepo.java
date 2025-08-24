package com.nagesh.bank.app.RealTimeBankProject.repo;

import com.nagesh.bank.app.RealTimeBankProject.entity.Account;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AccountRepo extends JpaRepository<Account,Long> {
    Optional<Account> findByAccountNumber(String accountNumber);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    //When one transaction fetches a row with this lock,
    // no other transaction can read or update that row until the first one finishes.
    @Query("SELECT A FROM Account A WHERE A.accountNumber=:accountNumber")
    Optional<Account> findByAccountNumberForUpdate(@Param("accountNumber")String accountNumber);
}
