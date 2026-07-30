package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fee_policies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeePolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "policy_id")
    private Integer policyId;

    @Column(name = "base_time", nullable = false)
    private Integer baseTime;

    @Column(name = "base_fee", nullable = false)
    private Integer baseFee;

    @Column(name = "extra_time", nullable = false)
    private Integer extraTime;

    @Column(name = "extra_fee", nullable = false)
    private Integer extraFee;

    @Column(name = "daily_max_fee", nullable = false)
    private Integer dailyMaxFee;

    @Column(name = "grace_period", nullable = false)
    private Integer gracePeriod;
}
