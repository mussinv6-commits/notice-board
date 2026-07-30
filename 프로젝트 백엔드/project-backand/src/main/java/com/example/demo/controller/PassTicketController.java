package com.example.demo.controller;

import com.example.demo.entity.PassTicket;
import com.example.demo.entity.Member;
import com.example.demo.repository.PassTicketRepository;
import com.example.demo.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/passes")
@CrossOrigin(origins = "*") // 프론트 연동 허용
public class PassTicketController {

    @Autowired
    private PassTicketRepository passTicketRepository;

    @Autowired
    private MemberRepository memberRepository;

    // 정기권 신청 API
    @PostMapping("/apply")
    public ResponseEntity<?> applyForPass(@RequestBody Map<String, String> request) {
        try {
            Integer userId = Integer.parseInt(request.get("userId"));
            String plate = request.get("plate");
            String passType = request.get("passType");

            Optional<Member> userOpt = memberRepository.findById(userId);
            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("회원 정보를 찾을 수 없습니다.");
            }

            // 정기권 생성 및 설정
            PassTicket ticket = new PassTicket();
            ticket.setMember(userOpt.get());
            ticket.setPlate(plate);
            ticket.setPassType(passType);
            ticket.setStartDate(LocalDate.now()); // 오늘부터 시작한다고 가정
            
            // 종류에 따른 만료일 설정
            if ("1개월".equals(passType)) ticket.setEndDate(LocalDate.now().plusMonths(1));
            else if ("3개월".equals(passType)) ticket.setEndDate(LocalDate.now().plusMonths(3));
            else if ("6개월".equals(passType)) ticket.setEndDate(LocalDate.now().plusMonths(6));
            else if ("1년".equals(passType)) ticket.setEndDate(LocalDate.now().plusYears(1));
            else ticket.setEndDate(LocalDate.now().plusMonths(1)); // 기본 1개월

            ticket.setStatus("승인 대기"); // 초기 상태

            PassTicket savedTicket = passTicketRepository.save(ticket);
            return ResponseEntity.ok(savedTicket);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("정기권 신청 중 오류 발생: " + e.getMessage());
        }
    }

    // 내 정기권 조회 API
    @GetMapping("/my")
    public ResponseEntity<?> getMyPasses(@RequestParam Integer userId) {
        List<PassTicket> tickets = passTicketRepository.findByMemberSeq(userId);
        return ResponseEntity.ok(tickets);
    }

    // [관리자용] 모든 정기권 조회 API
    @GetMapping("/all")
    public ResponseEntity<?> getAllPasses() {
        List<PassTicket> tickets = passTicketRepository.findAll();
        return ResponseEntity.ok(tickets);
    }

    // [관리자용] 정기권 승인 처리 API
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approvePass(@PathVariable Long id) {
        Optional<PassTicket> ticketOpt = passTicketRepository.findById(id);
        if (ticketOpt.isPresent()) {
            PassTicket ticket = ticketOpt.get();
            ticket.setStatus("승인 완료");
            passTicketRepository.save(ticket);
            return ResponseEntity.ok(ticket);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("정기권을 찾을 수 없습니다.");
    }
}
