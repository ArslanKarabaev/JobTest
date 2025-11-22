package com.example.jobtest.Utils;

import com.example.jobtest.Dto.AccountDto;
import com.example.jobtest.Entity.Account;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountMappingUtil {
    public AccountDto mapToAccountDto(Account account){
        AccountDto accountDto = new AccountDto();
        accountDto.setAccountId(account.getAccountId());
        accountDto.setAccountNum(account.getAccountNum());
        accountDto.setBalance(account.getBalance());
        accountDto.setUser(account.getUser());
        return accountDto;
    }

    public Account mapToAccount(AccountDto accountDto){
        Account account = new Account();
        account.setAccountId(accountDto.getAccountId());
        account.setAccountNum(accountDto.getAccountNum());
        account.setBalance(accountDto.getBalance());
        account.setUser(accountDto.getUser());
        return account;
    }
}
