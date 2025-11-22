package com.example.jobtest.Controller.Request;

import com.example.jobtest.Entity.Account;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request body for deposit or withdraw money")
public class AccountReq{
    private Long accountId;
    private double amount;

    public AccountReq(Long accountId, double amount) {
        this.accountId = accountId;
        this.amount = amount;
    }

    public AccountReq() {
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
