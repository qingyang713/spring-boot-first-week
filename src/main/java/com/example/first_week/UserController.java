package com.example.first_week;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    // 查询参数：/user?name=Tom
    @GetMapping("/user")
    public String byName(@RequestParam String name) {
        return "查到用户：" + name;
    }

    // 路径参数：/user/123
    @GetMapping("/user/{id}")
    public String byId(@PathVariable int id) {
        return "用户编号：" + id;
    }

    // 请求体：POST /user，body 带 JSON
    @PostMapping("/user")
    public String create(@RequestBody UserRequest req) {
        return "创建用户：" + req.getName() + "，年龄：" + req.getAge();
    }

    @Value("${app.name}")
    private String appName;

    @GetMapping("/app")
    public String appInfo() {
        return "应用名：" + appName;
    }

}