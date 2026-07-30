package com.example.demo.repository;

import com.example.demo.entity.PassTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PassTicketRepository extends JpaRepository<PassTicket, Long> {
    List<PassTicket> findByMemberSeq(Integer memberSeq);
    List<PassTicket> findByPlate(String plate);
}
