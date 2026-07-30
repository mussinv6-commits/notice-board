package com.example.demo.controller;

import com.example.demo.entity.Parking;
import com.example.demo.repository.ParkingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/parking")
@CrossOrigin(origins = "*") // 프론트 연동 허용
public class ParkingController {

    @Autowired
    private ParkingRepository parkingRepository;

    // 차량 번호로 내 차 위치 검색 (예: /api/parking/search?plate=123)
    @GetMapping("/search")
    public ResponseEntity<?> searchParking(@RequestParam String plate) {
        // 입력한 번호가 포함된 모든 차량을 찾음 (예: "1234" 검색 -> "12가 1234" 도 찾아짐)
        List<Parking> results = parkingRepository.findByPlateContaining(plate);
        return ResponseEntity.ok(results);
    }

    // 전체 주차 현황 조회 (총 주차 면수, 주차된 차량 목록 등)
    @GetMapping("/status")
    public ResponseEntity<?> getParkingStatus() {
        long occupied = parkingRepository.count();
        List<Parking> allParkedCars = parkingRepository.findAll();
        
        java.util.Map<String, Object> status = new java.util.HashMap<>();
        status.put("totalSpaces", 250);
        status.put("occupied", occupied);
        status.put("vacant", 250 - occupied);
        status.put("parkedCars", allParkedCars);
        
        return ResponseEntity.ok(status);
    }

    // 테스트를 위한 샘플 데이터(가짜 주차된 차량들) 생성기
    @Bean
    public CommandLineRunner initParkingData(ParkingRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Parking("12가 3456", "B1", "A-12", LocalDateTime.now().minusHours(2)));
                repository.save(new Parking("34나 5678", "B2", "C-05", LocalDateTime.now().minusMinutes(45)));
                repository.save(new Parking("99다 1111", "B1", "B-08", LocalDateTime.now().minusHours(5)));
                repository.save(new Parking("00라 0000", "B3", "D-22", LocalDateTime.now().minusDays(1)));
                System.out.println("✅ 주차장 샘플 데이터가 성공적으로 생성되었습니다!");
            }
        };
    }
}
