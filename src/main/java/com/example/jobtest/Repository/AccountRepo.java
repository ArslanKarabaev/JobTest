package com.example.jobtest.Repository;

import com.example.jobtest.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepo extends JpaRepository<Account, Long> {
    @Query("select a from Account a where a.accountId = ?1")
    Optional<Account> findAccountById(Long id);

    @Query("select a from Account a where a.user.userId = ?1")
    List<Account> findAccountsByUserId(Long id);


    boolean existsByAccountNum(String accountNum);
}

