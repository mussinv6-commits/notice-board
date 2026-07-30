package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "board")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seq;

    // 문서에는 UNIQUE로 되어 있었으나, 여러 글을 쓰려면 UNIQUE를 제거해야 합니다.
    @Column(name = "seller_login", nullable = false, length = 50)
    private String sellerLogin;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    @Builder.Default
    private Integer readcount = 0;
}
