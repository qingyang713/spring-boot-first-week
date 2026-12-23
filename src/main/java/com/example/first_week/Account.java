package com.example.first_week;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

@TableName("accounts")
public class Account {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Integer balance;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getBalance() { return balance; }
    public void setBalance(Integer balance) { this.balance = balance; }

}
