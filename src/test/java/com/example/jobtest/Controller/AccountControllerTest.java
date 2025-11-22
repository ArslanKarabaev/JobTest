package com.example.jobtest.Controller;

import com.example.jobtest.Config.AccountTestConfig;
import com.example.jobtest.Controller.Request.AccountReq;
import com.example.jobtest.Controller.Request.CreateAccountReq;
import com.example.jobtest.Dto.AccountDto;
import com.example.jobtest.Entity.Account;
import com.example.jobtest.Service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(AccountController.class)
@ContextConfiguration(classes = {AccountController.class, AccountTestConfig.class})
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateAccount() throws Exception {
        Account account = new Account();
        account.setAccountNum("123456789");
        account.setBalance(1000.0);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/Test/Account/createAccount")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(account)))
                .andExpect(status().isCreated());

        verify(accountService, times(1)).createAccount(any(CreateAccountReq.class));
    }

    @Test
    public void testDeposit() throws Exception {
        AccountReq req = new AccountReq();
        req.setAccountId(1L);
        req.setAmount(500.0);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/Test/Account/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(accountService, times(1)).deposit(any(AccountReq.class));
    }

    @Test
    public void testWithdraw() throws Exception {
        AccountReq req = new AccountReq();
        req.setAccountId(1L);
        req.setAmount(200.0);

        mockMvc.perform(MockMvcRequestBuilders.put("/api/v1/Test/Account/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(accountService, times(1)).withdraw(any(AccountReq.class));
    }

    @Test
    public void testGetAllAccounts() throws Exception {
        AccountDto accountDto = new AccountDto();
        accountDto.setAccountId(1L);
        accountDto.setAccountNum("123456789");
        accountDto.setBalance(1000.0);

        List<AccountDto> accountDtoList = Collections.singletonList(accountDto);

        Mockito.when(accountService.getUserAccountsDto(1L)).thenReturn(accountDtoList);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/Test/Account/getAllAccounts/{accountId}", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].accountId").value(1L))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].accountNum").value("123456789"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].balance").value(1000.0));
    }
}