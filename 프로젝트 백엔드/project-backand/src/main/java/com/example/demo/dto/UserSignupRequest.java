package com.example.demo.dto;

public class UserSignupRequest {
    private String userId;
    private String password;
    private String name;
    private String email;
    private String carNum;
    private String userType;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCarNum() { return carNum; }
    public void setCarNum(String carNum) { this.carNum = carNum; }
    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
}
