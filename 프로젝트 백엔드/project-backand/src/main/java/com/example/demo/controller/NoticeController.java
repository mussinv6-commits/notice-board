package com.example.demo.controller;

import com.example.demo.entity.Notice;
import com.example.demo.repository.NoticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/notices")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class NoticeController {

    @Autowired
    private NoticeRepository noticeRepository;

    // 특정 타입(공지사항 or 자유게시판)의 글 목록을 불러오는 API
    @GetMapping("/list")
    public ResponseEntity<?> getNotices(@RequestParam String type) {
        List<Notice> notices = noticeRepository.findByTypeOrderByCreatedAtDesc(type);
        return ResponseEntity.ok(notices);
    }

    // 새로운 글을 작성하는 API (주로 자유게시판 용도)
    @PostMapping("/write")
    public ResponseEntity<?> writeNotice(@RequestBody Map<String, String> request) {
        try {
            String type = request.getOrDefault("type", "BOARD");
            String title = request.get("title");
            String content = request.get("content");
            String author = request.get("author");

            Notice notice = new Notice(type, title, content, author, LocalDateTime.now());
            Notice savedNotice = noticeRepository.save(notice);
            return ResponseEntity.ok(savedNotice);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("글쓰기 중 오류 발생: " + e.getMessage());
        }
    }

    // 게시글 삭제 API
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotice(@PathVariable Long id) {
        try {
            noticeRepository.deleteById(id);
            return ResponseEntity.ok("삭제 완료");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("삭제 중 오류 발생");
        }
    }

    // 초기 샘플 데이터 (테스트용)
    @Bean
    public CommandLineRunner initNoticeData(NoticeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Notice("NOTICE", "추석 연휴 쇼핑몰 단축 영업 안내", "추석 연휴 기간 영업시간이 단축됩니다.", "관리자", LocalDateTime.now().minusDays(1)));
                repository.save(new Notice("NOTICE", "당일 3만원 이상 구매 고객 무료 주차 2시간", "오늘 3만원 이상 구매 시 무료 주차 2시간 혜택을 드립니다.", "관리자", LocalDateTime.now().minusDays(3)));
                
                repository.save(new Notice("BOARD", "지하 1층에 새로 오픈한 마라탕집 존맛", "어제 먹고 왔는데 진짜 맛있네요. 다들 가보세요!", "마라러버", LocalDateTime.now().minusHours(5)));
                repository.save(new Notice("BOARD", "혹시 지상 주차장 만차인가요?", "지금 차 가지고 가고 있는데 주차 자리 있나요?", "초보운전", LocalDateTime.now().minusMinutes(30)));
                System.out.println("✅ 공지사항 및 게시판 샘플 데이터가 성공적으로 생성되었습니다!");
            }
        };
    }
}
