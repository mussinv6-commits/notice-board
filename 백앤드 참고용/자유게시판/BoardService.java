package com.mbc.project.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mbc.project.dao.BoardDao;
import com.mbc.project.dao.UserMemberDao;
import com.mbc.project.dto.BoardDto;
import com.mbc.project.dto.UserMemberDto;

@Service
@Transactional
public class BoardService {

	private final BoardDao dao;
	private final UserMemberDao userDao;

	public BoardService(BoardDao dao, UserMemberDao userDao) {
		this.dao = dao;
		this.userDao = userDao;
	}

	// 게시글 목록 조회 (검색 및 페이징 기능 포함)
	public Map<String, Object> list(String keyword, int page, int size) {
		int offset = (page - 1) * size;
		List<BoardDto> boardList = dao.list(keyword, offset, size);
		int totalCount = dao.count(keyword);

		Map<String, Object> result = new HashMap<>();
		result.put("list", boardList);
		result.put("totalCount", totalCount);
		result.put("currentPage", page);
		result.put("totalPages", (int) Math.ceil((double) totalCount / size));
		
		return result;
	}

	// 게시글 작성
	public boolean write(BoardDto dto) {
		return dao.write(dto) > 0;
	}

	// 게시글 상세 조회 (조회수 1 증가 + 글 정보 반환)
	public BoardDto detail(Long seq) {
		dao.updateReadCount(seq);
		return dao.findById(seq);
	}

	// 게시글 수정 (본인 글만)
	public boolean update(Long seq, String writerId, String title, String content) {
		BoardDto post = dao.findById(seq);
		if (post == null || !post.getWriterId().equals(writerId)) {
			return false;
		}
		BoardDto dto = new BoardDto();
		dto.setSeq(seq);
		dto.setWriterId(writerId);
		dto.setTitle(title);
		dto.setContent(content);
		return dao.update(dto) > 0;
	}

	// 게시글 삭제 (본인 글이거나 관리자일 때)
	public boolean delete(Long seq, String writerId) {
		BoardDto post = dao.findById(seq);
		if (post == null) {
			return false;
		}
		
		UserMemberDto user = userDao.findById(writerId);
		boolean isAdmin = (user != null && user.getAuth() == 1);
		
		if (!post.getWriterId().equals(writerId) && !isAdmin) {
			return false;
		}
		return dao.delete(seq) > 0;
	}
}
