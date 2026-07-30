package com.example.demo.controller;

import com.example.demo.dto.UserLoginRequest;
import com.example.demo.dto.UserSignupRequest;
import com.example.demo.dto.UserUpdateRequest;
import com.example.demo.entity.Member;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*") // 프론트엔드 연결을 위한 CORS 허용
public class UserController {

    @Autowired
    private UserService userService;

    // 아이디 중복 확인 API (/check-id)
    @GetMapping("/check-id")
    public ResponseEntity<?> checkId(@RequestParam String userId) {
        boolean exists = userService.checkId(userId);
        Map<String, Boolean> response = new HashMap<>();
        response.put("exists", exists);
        return ResponseEntity.ok(response);
    }

    // 일반 회원 가입 API
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody UserSignupRequest request) {
        try {
            Object savedMember = userService.signup(request);
            return ResponseEntity.ok(savedMember);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("회원가입 중 오류가 발생했습니다. 원인: " + e.getMessage());
        }
    }

    // 일반 회원 로그인 API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginRequest request) {
        try {
            Map<String, Object> responseData = userService.login(request);
            return ResponseEntity.ok(responseData);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    // 마이페이지: 회원 정보 수정 API
    @PutMapping("/{seq}")
    public ResponseEntity<?> updateUser(@PathVariable Integer seq, @RequestBody UserUpdateRequest request) {
        try {
            Member savedMember = userService.updateUser(seq, request);
            return ResponseEntity.ok(savedMember);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("회원 정보 수정 중 오류가 발생했습니다.");
        }
    }
}
