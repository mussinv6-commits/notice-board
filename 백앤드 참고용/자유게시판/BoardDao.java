package com.mbc.project.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.mbc.project.dto.BoardDto;

@Mapper
@Repository
public interface BoardDao {
	// 게시글 목록 조회 (삭제 안 된 글만, 검색 및 페이징 포함)
	List<BoardDto> list(@Param("keyword") String keyword, @Param("offset") int offset, @Param("limit") int limit);
	// 게시글 전체 개수 조회
	int count(@Param("keyword") String keyword);
	// 게시글 작성
	int write(BoardDto dto);
	// 게시글 상세 조회 (본인 글 확인용)
	BoardDto findById(Long seq);
	// 게시글 조회수 증가
	int updateReadCount(Long seq);
	// 게시글 수정 (본인 글만)
	int update(BoardDto dto);
	// 게시글 삭제 (소프트 삭제)
	int delete(Long seq);
}
