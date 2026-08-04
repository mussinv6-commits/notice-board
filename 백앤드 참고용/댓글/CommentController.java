package com.mbc.project.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.mbc.project.dto.CommentDto;
import com.mbc.project.service.CommentService;

@RestController
public class CommentController {
    
    private final CommentService service;
    
    public CommentController(CommentService service) { 
        this.service = service; 
    }
    
    // 현재 로그인된 유저 ID 가져오기
    private String currentUserId() { 
        return SecurityContextHolder.getContext().getAuthentication().getName(); 
    }
    
    // 특정 게시글의 댓글 목록 조회
    @GetMapping("/api/comment/list")
    public List<CommentDto> list(@RequestParam Long boardSeq) {
        return service.list(boardSeq);
    }
    
    // 댓글 작성
    @PostMapping("/api/comment/write")
    public boolean write(@RequestBody Map<String, String> body) {
        CommentDto dto = new CommentDto();
        dto.setBoardSeq(Long.parseLong(body.get("boardSeq")));
        dto.setWriterId(currentUserId());
        dto.setContent(body.get("content"));
        return service.write(dto);
    }
    
    // 댓글 수정 (본인 글만)
    @PostMapping("/api/comment/update")
    public boolean update(@RequestBody Map<String, String> body) {
        return service.update(Long.parseLong(body.get("seq")), currentUserId(), body.get("content"));
    }
    
    // 댓글 삭제 (본인 글만)
    @PostMapping("/api/comment/delete")
    public boolean delete(@RequestBody Map<String, String> body) {
        return service.delete(Long.parseLong(body.get("seq")), currentUserId());
    }
}
