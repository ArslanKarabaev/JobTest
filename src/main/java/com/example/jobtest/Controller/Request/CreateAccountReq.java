package com.example.jobtest.Controller.Request;

import com.example.jobtest.Entity.Account;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
@Schema(description = "Request body for create new Account")
public class CreateAccountReq extends Account {
    @Schema(description = "Number of Account", example = "123456")
    private String accountNum;
    @Schema(description = "Account balance", example = "100.00")
    private Double balance;
    @Schema(description = "Account owner`s id", example = "1")
    @Column(insertable = false, updatable = false)
    private Long userId;

    public CreateAccountReq(String accountNum, Double balance, Long userId) {
        this.accountNum = accountNum;
        this.balance = balance;
        this.userId = userId;
    }

    public CreateAccountReq() {

    }

    public String getAccountNum() {
        return accountNum;
    }

    public void setAccountNum(String accountNum) {
        this.accountNum = accountNum;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
