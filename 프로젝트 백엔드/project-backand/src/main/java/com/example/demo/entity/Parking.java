package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "parking_status")
public class Parking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String plate; // 차량 번호

    @Column(nullable = false)
    private String floor; // 주차된 층 (예: "B1", "B2")

    @Column(nullable = false)
    private String zone; // 주차 기둥/구역 (예: "A-12", "C-3")

    @Column(nullable = false)
    private LocalDateTime entryTime; // 입차 시간

    public Parking() {}

    public Parking(String plate, String floor, String zone, LocalDateTime entryTime) {
        this.plate = plate;
        this.floor = floor;
        this.zone = zone;
        this.entryTime = entryTime;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }
}
