package com.example.first_week;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

@Service
public class AuthService {
    private final AppUserMapper appUserMapper;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(AppUserMapper appUserMapper, JwtUtil jwtUtil) {
        this.appUserMapper = appUserMapper;
        this.jwtUtil = jwtUtil;
    }

    public String register(AuthRequest req) {
        Long count = appUserMapper.selectCount(
                new LambdaQueryWrapper<AppUser>().eq(AppUser::getUsername, req.getUsername()));
        if (count > 0) throw new IllegalArgumentException("用户名已存在");
        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setPasswordHash(encoder.encode(req.getPassword())); // 只存哈希
        appUserMapper.insert(user);
        return jwtUtil.createToken(user.getId(), user.getUsername());
    }

    public String login(AuthRequest req) {
        AppUser user = appUserMapper.selectOne(
                new LambdaQueryWrapper<AppUser>().eq(AppUser::getUsername, req.getUsername()));
        if (user == null || !encoder.matches(req.getPassword(), user.getPasswordHash()))
            throw new IllegalArgumentException("用户名或密码错误");
        return jwtUtil.createToken(user.getId(), user.getUsername());
    }
}
