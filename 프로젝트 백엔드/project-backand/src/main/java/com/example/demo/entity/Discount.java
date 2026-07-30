package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "discounts")
public class Discount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 할인을 부여한 상인 (어떤 가게에서 줬는지)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_user_id", nullable = false)
    private SellerMember shopUser;

    @Column(nullable = false)
    private String plate; // 손님의 차량 번호

    @Column(nullable = false)
    private String discountType; // "1시간 무료", "2시간 무료", "종일 무료" 등

    private LocalDateTime appliedAt; // 할인 적용 시간

    public Discount() {}

    public Discount(SellerMember shopUser, String plate, String discountType, LocalDateTime appliedAt) {
        this.shopUser = shopUser;
        this.plate = plate;
        this.discountType = discountType;
        this.appliedAt = appliedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public SellerMember getShopUser() { return shopUser; }
    public void setShopUser(SellerMember shopUser) { this.shopUser = shopUser; }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getDiscountType() { return discountType; }
    public void setDiscountType(String discountType) { this.discountType = discountType; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }
}
