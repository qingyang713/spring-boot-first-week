package com.example.first_week;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    
    private final AccountMapper accountMapper;

    public AccountService(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    @Transactional
    public void transfer(Long fromId, Long toId, int amount) {
        Account from = accountMapper.selectById(fromId);
        Account to = accountMapper.selectById(toId);

        from.setBalance(from.getBalance() - amount);
        accountMapper.updateById(from);
        // if (true) {
        //     throw new RuntimeException("模拟转账中途系统崩溃");
        // }

        to.setBalance(to.getBalance() + amount);
        accountMapper.updateById(to);
    }
}
