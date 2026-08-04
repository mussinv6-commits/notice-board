package com.mbc.project.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mbc.project.dto.BoardDto;
import com.mbc.project.service.BoardService;

@RestController
public class BoardController {

	private final BoardService service;

	public BoardController(BoardService service) {
		this.service = service;
	}

	// 로그인한 사용자 아이디 (JWT 토큰에서 추출)
	private String currentUserId() {
		return SecurityContextHolder.getContext().getAuthentication().getName();
	}

	// 게시글 목록 조회 (검색 및 페이징 기능 추가)
	@GetMapping("/api/board/list")
	public Map<String, Object> list(@RequestParam(required = false) String keyword,
									@RequestParam(defaultValue = "1") int page,
									@RequestParam(defaultValue = "10") int size) {
		System.out.println("BoardController list()" + new Date());
		return service.list(keyword, page, size);
	}

	// 게시글 작성
	@PostMapping("/api/board/write")
	public boolean write(@RequestBody Map<String, String> body) {
		System.out.println("BoardController write()" + new Date());

		BoardDto dto = new BoardDto();
		dto.setWriterId(currentUserId());
		dto.setTitle(body.get("title"));
		dto.setContent(body.get("content"));
		return service.write(dto);
	}

	// 게시글 상세 조회 (조회수 증가 포함)
	@GetMapping("/api/board/detail")
	public BoardDto detail(@RequestParam Long seq) {
		System.out.println("BoardController detail() seq=" + seq + " " + new Date());
		return service.detail(seq);
	}

	// 게시글 수정 (본인 글만)
	@PostMapping("/api/board/update")
	public boolean update(@RequestBody Map<String, String> body) {
		System.out.println("BoardController update()" + new Date());

		return service.update(
				Long.parseLong(body.get("seq")),
				currentUserId(),
				body.get("title"),
				body.get("content"));
	}

	// 게시글 삭제 (본인 글만)
	@PostMapping("/api/board/delete")
	public boolean delete(@RequestBody Map<String, String> body) {
		System.out.println("BoardController delete()" + new Date());

		return service.delete(Long.parseLong(body.get("seq")), currentUserId());
	}
}
