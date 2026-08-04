package com.mbc.project.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.mbc.project.dto.MemberDto;

@Mapper
@Repository
/* 
 * [ MemberDao: 일반 회원 정보 관리자 ]
 * 
 * "Dao"는 Database Access Object의 줄임말이에요. 
 * 즉, 데이터베이스(DB)라는 '창고'에 직접 가서 회원 데이터를 꺼내오거나 새로 넣는 심부름꾼입니다.
 * 이 파일은 옛날부터 쓰던 기본 심부름꾼으로, 회원의 전체 목록을 보거나 내 정보를 수정하는 등의
 * "일반적인 회원 관리" 일을 전담하고 있습니다.
 */
public interface MemberDao {
	
	// 전체 조회 (목록용)
    List<MemberDto> allmember();
    // 회원 가입
    int addmember(MemberDto dto);
    // 로그인
    MemberDto login(MemberDto dto); 
    // ID 중복확인
    int idcheck(String id);
    // 회원 상세 정보 조회 (아이디로 조회)
    MemberDto getMember(@Param("id") String id);
    // 회원 정보 수정 (내 정보 변경)
    int updateMember(MemberDto dto);
}
    

