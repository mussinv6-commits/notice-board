package com.mbc.project.dao;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import com.mbc.project.dto.CommentDto;

@Mapper
@Repository
public interface CommentDao {
    // 특정 게시글의 댓글 목록 조회
    List<CommentDto> list(Long boardSeq);
    // 댓글 작성
    int write(CommentDto dto);
    // 특정 댓글 단건 조회 (본인 확인용)
    CommentDto findById(Long seq);
    // 댓글 수정
    int update(CommentDto dto);
    // 댓글 삭제
    int delete(Long seq);
}
