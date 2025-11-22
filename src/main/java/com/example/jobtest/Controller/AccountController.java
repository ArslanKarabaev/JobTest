package com.example.jobtest.Controller;

import com.example.jobtest.Controller.Request.AccountReq;
import com.example.jobtest.Controller.Request.CreateAccountReq;
import com.example.jobtest.Dto.AccountDto;
import com.example.jobtest.Entity.Account;
import com.example.jobtest.Service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping(path = "api/v1/Test/Account")
@Tag(name = "Account Management", description = "Operations related to accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @Operation(
            summary = "Create Account for User",
            description = "Create Account for User"
    )
    @PostMapping(path = "/createAccount")
    public void createAccount(@Valid @RequestBody CreateAccountReq account){
        accountService.createAccount(account);
    }

    @Operation(
            summary = "Deposit",
            description = "Deposit money"
    )
    @PutMapping(path = "/deposit")
    public void deposit(@Valid @RequestBody AccountReq req){
        accountService.deposit(req);
    }

    @Operation(
            summary = "Withdraw",
            description = "Withdraw cash"
    )
    @PutMapping(path = "/withdraw")
    public void withdraw(@Valid @RequestBody AccountReq req){
        accountService.withdraw(req);
    }

    @Operation(
            summary = "Get all accounts for User",
            description = "Get all accounts for User"
    )
    @GetMapping(path = "/getAllAccounts/{userId}")
    public ResponseEntity<List<AccountDto>> getAllAccounts(@PathVariable("userId") Long userId){
        return ResponseEntity.ok(accountService.getUserAccountsDto(userId));
    }
}
