package com.example.first_week;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String getUserName(int id) {
        return "用户" + id;
    }
}
