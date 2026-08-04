package com.mbc.project.service;

import com.mbc.project.dao.UserMemberDao;
import com.mbc.project.dto.UserMemberDto;
import com.mbc.project.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    private final UserMemberDao userMemberDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserMemberDao userMemberDao, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userMemberDao = userMemberDao;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public void register(UserMemberDto userDto) {
        if (userMemberDao.findById(userDto.getId()) != null) {
            throw new RuntimeException("User already exists");
        }
        userDto.setPw(passwordEncoder.encode(userDto.getPw()));
        userMemberDao.insertUser(userDto);
    }

    public Map<String, String> login(String id, String rawPw) {
        UserMemberDto user = userMemberDao.findById(id);
        
        if (user == null || !passwordEncoder.matches(rawPw, user.getPw())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(user.getId(), String.valueOf(user.getAuth()));
        
        Map<String, String> result = new HashMap<>();
        result.put("accessToken", token);
        result.put("id", user.getId());
        result.put("name", user.getName());
        result.put("auth", String.valueOf(user.getAuth()));
        return result;
    }
}
