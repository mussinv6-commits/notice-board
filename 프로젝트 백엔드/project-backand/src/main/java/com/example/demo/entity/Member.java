package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "member")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seq;

    @Column(name = "user_id", nullable = false, unique = true, length = 20)
    private String userId;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 20)
    private String email;

    @Column(name = "car_num", nullable = false, length = 10)
    private String carNum;

    @Column(nullable = false)
    private Integer auth = 3;

    public Member() {}

    public Member(String userId, String password, String name, String email, String carNum, Integer auth) {
        this.userId = userId;
        this.password = password;
        this.name = name;
        this.email = email;
        this.carNum = carNum;
        this.auth = auth != null ? auth : 3;
    }

    public Integer getSeq() { return seq; }
    public void setSeq(Integer seq) { this.seq = seq; }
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
    public Integer getAuth() { return auth; }
    public void setAuth(Integer auth) { this.auth = auth; }
}
