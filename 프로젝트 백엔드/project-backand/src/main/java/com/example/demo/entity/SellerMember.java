package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seller_member")
public class SellerMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seq;

    @Column(name = "seller_login", nullable = false, unique = true, length = 20)
    private String sellerLogin;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 20)
    private String email;

    @Column(name = "car_num", nullable = false, length = 10)
    private String carNum;

    // stores 테이블과의 FK 설정
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(name = "store_name", nullable = false, length = 50)
    private String storeName;

    @Column(nullable = false)
    private Integer auth = 2;

    public SellerMember() {}

    public SellerMember(String sellerLogin, String password, String name, String email, String carNum, Store store, String storeName, Integer auth) {
        this.sellerLogin = sellerLogin;
        this.password = password;
        this.name = name;
        this.email = email;
        this.carNum = carNum;
        this.store = store;
        this.storeName = storeName;
        this.auth = auth != null ? auth : 2;
    }

    public Integer getSeq() { return seq; }
    public void setSeq(Integer seq) { this.seq = seq; }
    public String getSellerLogin() { return sellerLogin; }
    public void setSellerLogin(String sellerLogin) { this.sellerLogin = sellerLogin; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCarNum() { return carNum; }
    public void setCarNum(String carNum) { this.carNum = carNum; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }
    public Integer getAuth() { return auth; }
    public void setAuth(Integer auth) { this.auth = auth; }
}
