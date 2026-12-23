package com.example.first_week;

import org.springframework.web.bind.annotation.*;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import java.util.*;

@RestController
public class HelloController {

    private final UserService userService;
    private final AppProperties appProperties;
    private final UserMapper userMapper;
    private final AccountService accountService;
    private final AccountMapper accountMapper;

    public HelloController(UserService userService, AppProperties appProperties, UserMapper userMapper, AccountService accountService, AccountMapper accountMapper) {
        this.userService = userService;
        this.appProperties = appProperties;
        this.userMapper = userMapper;
        this.accountService = accountService;
        this.accountMapper = accountMapper;
    }

    @GetMapping("/db/users")
    public List<User> dbUsers() {
        return userMapper.selectList(null);
    }

    @GetMapping("/db/accounts")
    public  List<Account> dbAccounts() {
        return accountMapper.selectList(null);
    }

    @GetMapping("/users/age")
    public List<User> byAge(@RequestParam int min) {
        return userMapper.selectList(
            new LambdaQueryWrapper<User>().gt(User::getAge, min)    
        );
    }

    @GetMapping("/users/search")
    public List<User> search(@RequestParam String keyword) {
        return userMapper.selectList(
            new LambdaQueryWrapper<User>().like(User::getName, keyword)
        );
    }

    @GetMapping("/users/filter")
    public List<User> filter() {
        return userMapper.selectList(
            new LambdaQueryWrapper<User>()
                .gt(User::getAge, 20)
                .like(User::getName, "c")
                .orderByDesc(User::getAge)
        );
    }

    @GetMapping("/transfer")
    public String transfer() {
        accountService.transfer(1L, 2L, 100);
        return "转账完成";
    }
}