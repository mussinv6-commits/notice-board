package com.mbc.project.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mbc.project.dao.UserMemberDao;
import com.mbc.project.dto.NoticeDto;
import com.mbc.project.dto.UserMemberDto;
import com.mbc.project.service.NoticeService;

@RestController
public class NoticeController {
    // 2. 공지사항 (notice) 기능

    @Autowired
    private NoticeService noticeService;

    @Autowired
    private UserMemberDao userMemberDao;
	
    // 공지사항 전체 목록 조회
    @PostMapping("/allnotice")
    public List<NoticeDto> allnotice() {
        System.out.println("BoardController allnotice() " + new Date());
        return noticeService.getNoticeList(); // 공지사항 목록을 반환
    }

    // 공지사항 등록 (관리자용)
    @PostMapping("/addnotice")
    public int addnotice(@RequestBody NoticeDto dto) {
        System.out.println("NoticeController addnotice() " + new Date());
        
        // 1. 현재 접속 중인 사람의 아이디 가져오기
        String loginId = SecurityContextHolder.getContext().getAuthentication().getName();
        
        // 2. DB에서 이 사람의 상세 정보(권한 등) 확인
        UserMemberDto user = userMemberDao.findById(loginId);
        
        // 3. 권한(auth)이 1(관리자)이 아니면 단호하게 거부 (0 반환)
        if (user == null || user.getAuth() != 1) {
            System.out.println("접근 거부: 관리자가 아닌 사용자(" + loginId + ")가 공지사항 작성을 시도했습니다.");
            return 0;
        }
        
        // 4. 안전하게 검증되었으니 작성자 아이디를 본인 아이디로 강제 세팅 후 저장
        dto.setWriterId(loginId);
        return noticeService.writeNotice(dto); 
    }

    // 공지사항 상세보기 (조회수 증가 포함)
    @PostMapping("/detailnotice")
    public NoticeDto detailnotice(@RequestParam("seq") Long seq) {
        System.out.println("NoticeController detailnotice() " + new Date());
        return noticeService.getNoticeDetail(seq); // 공지 상세 정보를 반환
    }

    // 공지사항 삭제 (관리자용)
    @PostMapping("/deletenotice")
    public int deletenotice(@RequestParam("seq") Long seq) {
        System.out.println("NoticeController deletenotice() " + new Date());
        
        // 1. 현재 접속 중인 사람의 아이디 가져오기
        String loginId = SecurityContextHolder.getContext().getAuthentication().getName();
        
        // 2. DB에서 이 사람의 상세 정보(권한 등) 확인
        UserMemberDto user = userMemberDao.findById(loginId);
        
        // 3. 권한(auth)이 1(관리자)이 아니면 삭제 거부
        if (user == null || user.getAuth() != 1) {
            System.out.println("삭제 거부: 관리자가 아닌 사용자(" + loginId + ")가 삭제를 시도했습니다.");
            return 0;
        }
        
        // 4. 안전하게 검증되었으니 삭제 진행
        return noticeService.deleteNotice(seq);
    }

}
