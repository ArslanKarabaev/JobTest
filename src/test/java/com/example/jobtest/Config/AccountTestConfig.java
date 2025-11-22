package com.example.jobtest.Config;

import com.example.jobtest.Service.AccountService;
import org.mockito.Mockito;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AccountTestConfig {
    @Bean
    @Primary
    public AccountService accountService() {
        return Mockito.mock(AccountService.class);
    }
}
