package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pass_tickets")
public class PassTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 회원이 신청했는지 (User 엔티티와 관계 매핑)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_seq", nullable = false)
    private Member member;

    @Column(nullable = false)
    private String plate; // 등록된 차량 번호

    @Column(nullable = false)
    private String passType; // "1개월", "3개월", "6개월", "1년" 등

    private LocalDate startDate; // 정기권 시작일
    private LocalDate endDate; // 정기권 종료일

    @Column(nullable = false)
    private String status; // "승인 대기", "사용 중", "만료됨"

    public PassTicket() {}

    public PassTicket(Member member, String plate, String passType, LocalDate startDate, LocalDate endDate, String status) {
        this.member = member;
        this.plate = plate;
        this.passType = passType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getPassType() { return passType; }
    public void setPassType(String passType) { this.passType = passType; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
