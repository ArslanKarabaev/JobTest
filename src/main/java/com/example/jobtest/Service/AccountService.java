package com.example.jobtest.Service;

import com.example.jobtest.Controller.Request.AccountReq;
import com.example.jobtest.Controller.Request.CreateAccountReq;
import com.example.jobtest.Dto.AccountDto;
import com.example.jobtest.Entity.Account;
import com.example.jobtest.Repository.AccountRepo;
import com.example.jobtest.Repository.UserRepo;
import com.example.jobtest.Utils.AccountMappingUtil;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {
    private static final Logger logger = LoggerFactory.getLogger(AccountService.class);
    private final AccountRepo accountRepo;
    private final UserRepo userRepo;
    private final AccountMappingUtil accountMappingUtil;

    public AccountService(AccountRepo accountRepo, UserRepo userRepo, AccountMappingUtil accountMappingUtil) {
        this.accountRepo = accountRepo;
        this.userRepo = userRepo;
        this.accountMappingUtil = accountMappingUtil;
    }

    public void createAccount(CreateAccountReq accountReq) {
        logger.info("Attempting to create account with number: {}", accountReq.getAccountNum());

        // Проверка, существует ли уже аккаунт с таким номером
        if (accountRepo.existsByAccountNum(accountReq.getAccountNum())) {
            logger.error("Account with number {} already exists", accountReq.getAccountNum());
            throw new IllegalStateException("Account with number " + accountReq.getAccountNum() + " already exists");
        }

        Account account = new Account();
        account.setAccountNum(accountReq.getAccountNum());
        account.setUser(userRepo.findUserById(accountReq.getUserId()));
        account.setBalance(accountReq.getBalance());

        accountRepo.save(account);
        logger.info("Account with number {} created successfully", account.getAccountNum());

    }

    public void deposit(AccountReq req) {
        logger.info("Attempting to deposit {} to account with id: {}", req.getAmount(), req.getAccountId());
        Account account = accountRepo.findAccountById(req.getAccountId())
                .orElseThrow(() ->{
                    logger.error("Account with id {} not found", req.getAccountId());
                    return new IllegalStateException("Account with id: " + req.getAccountId() + " not found ");
                });

        if (req.getAmount() <= 0) {
            logger.error("Invalid amount {} for deposit", req.getAmount());
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        account.setBalance(account.getBalance() + req.getAmount());
        accountRepo.save(account);
        logger.info("Successfully deposited {} to account with id: {}", req.getAmount(), req.getAccountId());
    }

    public void withdraw(AccountReq req) {
        logger.info("Attempting to withdraw {} from account with id: {}", req.getAmount(), req.getAccountId());
        Account account = accountRepo.findAccountById(req.getAccountId())
                .orElseThrow(() -> {
                    logger.error("Account with id {} not found", req.getAccountId());
                    return new IllegalStateException("Account with id: " + req.getAccountId() + " not found");
                });

        if (req.getAmount() <= 0) {
            logger.error("Invalid withdrawal amount: {}. Amount must be greater than zero", req.getAmount());
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (account.getBalance() < req.getAmount()) {
            logger.error("Insufficient funds in account {} (balance: {}). Required amount: {}",account.getAccountNum(), account.getBalance(), req.getAmount());
            throw new IllegalStateException("Insufficient funds in account: " + account.getAccountNum());
        }

        account.setBalance(account.getBalance() - req.getAmount());
        accountRepo.save(account);
        logger.info("Successfully withdrew {} from account {}. New balance: {}", req.getAmount(), account.getAccountNum(), account.getBalance());
    }

    public List<Account> getUserAccounts(Long userId) {
        logger.info("Fetching all user`s accounts");
        return accountRepo.findAccountsByUserId(userId);
    }

    public List<AccountDto> getUserAccountsDto(Long userId) {
        logger.info("Fetching all user`s accounts as Dto");
        return getUserAccounts(userId).stream().map(accountMappingUtil::mapToAccountDto).collect(Collectors.toList());
    }
}