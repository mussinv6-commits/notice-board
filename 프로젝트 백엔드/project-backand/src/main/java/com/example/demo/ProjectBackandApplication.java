package com.example.demo;

import com.example.demo.entity.Member;
import com.example.demo.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProjectBackandApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectBackandApplication.class, args);
    }

    // 서버 구동 시 초기 관리자 계정 생성
    @Bean
    public CommandLineRunner initData(MemberRepository memberRepository) {
        return args -> {
            if (!memberRepository.findByUserId("admin").isPresent()) {
                Member admin = new Member(
                        "admin",
                        "admin",
                        "관리자",
                        "admin@admin.com",
                        "000가0000",
                        1
                );
                memberRepository.save(admin);
                System.out.println("✅ 기본 관리자 계정이 생성되었습니다. (아이디: admin)");
            }

            // 일반 고객(사용자) 테스트 계정 자동 생성
            if (!memberRepository.findByUserId("user").isPresent()) {
                Member normalUser = new Member(
                        "user",
                        "user",
                        "테스트유저",
                        "user@test.com",
                        "123가4567",
                        3 // 3: 일반 고객 회원
                );
                memberRepository.save(normalUser);
                System.out.println("✅ 기본 일반 고객 계정이 생성되었습니다. (아이디: user)");
            }
        };
    }
}
