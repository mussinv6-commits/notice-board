package com.example.demo.repository;

import com.example.demo.entity.Parking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParkingRepository extends JpaRepository<Parking, Long> {
    // 차량 번호의 일부만 입력해도 찾을 수 있도록 Containing 사용
    List<Parking> findByPlateContaining(String plate);
}
