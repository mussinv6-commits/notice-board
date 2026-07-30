package com.example.demo.service;

import com.example.demo.dto.UserLoginRequest;
import com.example.demo.dto.UserSignupRequest;
import com.example.demo.dto.UserUpdateRequest;
import com.example.demo.entity.Member;
import com.example.demo.entity.SellerMember;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.SellerMemberRepository;
import com.example.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private SellerMemberRepository sellerMemberRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional(readOnly = true)
    public boolean checkId(String userId) {
        return memberRepository.findByUserId(userId).isPresent() || sellerMemberRepository.findBySellerLogin(userId).isPresent();
    }

    @Transactional
    public Object signup(UserSignupRequest request) {
        if (memberRepository.findByUserId(request.getUserId()).isPresent() || sellerMemberRepository.findBySellerLogin(request.getUserId()).isPresent()) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        
        int authLevel = "상인 회원".equals(request.getUserType()) ? 2 : 3;

        // 프론트엔드에서 상인 가입 시 가게 선택 UI가 없으므로 일단 Member로 일괄 생성 (추후 상인 승인 절차 추가)
        Member member = new Member(
                request.getUserId(),
                request.getPassword(),
                request.getName(),
                request.getEmail(),
                request.getCarNum(),
                authLevel
        );
                
        return memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> login(UserLoginRequest request) {
        Map<String, Object> responseData = new HashMap<>();
        
        if ("상인 회원".equals(request.getUserType())) {
            Optional<SellerMember> sellerOpt = sellerMemberRepository.findBySellerLogin(request.getUserId());
            if (sellerOpt.isPresent() && sellerOpt.get().getPassword().equals(request.getPassword())) {
                SellerMember seller = sellerOpt.get();
                String token = jwtUtil.generateToken(seller.getSeq().longValue(), seller.getName(), String.valueOf(seller.getAuth()));
                responseData.put("token", token);
                responseData.put("member", seller); 
                return responseData;
            }
            // 임시 가입된 상인 확인 (Member 테이블에 auth=2로 저장됨)
            Optional<Member> memberOpt = memberRepository.findByUserId(request.getUserId());
            if (memberOpt.isPresent() && memberOpt.get().getPassword().equals(request.getPassword()) && memberOpt.get().getAuth() == 2) {
                Member member = memberOpt.get();
                String token = jwtUtil.generateToken(member.getSeq().longValue(), member.getName(), String.valueOf(member.getAuth()));
                responseData.put("token", token);
                responseData.put("member", member);
                return responseData;
            }
        } else if ("ADMIN".equals(request.getUserType())) {
            Optional<Member> memberOpt = memberRepository.findByUserId(request.getUserId());
            if (memberOpt.isPresent() && memberOpt.get().getPassword().equals(request.getPassword()) && memberOpt.get().getAuth() == 1) {
                Member member = memberOpt.get();
                String token = jwtUtil.generateToken(member.getSeq().longValue(), member.getName(), String.valueOf(member.getAuth()));
                responseData.put("token", token);
                responseData.put("member", member);
                return responseData;
            }
        } else {
            Optional<Member> memberOpt = memberRepository.findByUserId(request.getUserId());
            if (memberOpt.isPresent() && memberOpt.get().getPassword().equals(request.getPassword())) {
                Member member = memberOpt.get();
                String token = jwtUtil.generateToken(member.getSeq().longValue(), member.getName(), String.valueOf(member.getAuth()));
                responseData.put("token", token);
                responseData.put("member", member);
                return responseData;
            }
        }
        
        throw new IllegalArgumentException("아이디 또는 비밀번호가 일치하지 않습니다.");
    }

    @Transactional
    public Member updateUser(Integer seq, UserUpdateRequest request) {
        Member member = memberRepository.findById(seq)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            member.setPassword(request.getPassword());
        }
        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            member.setEmail(request.getEmail());
        }
        if (request.getCarNum() != null && !request.getCarNum().isEmpty()) {
            member.setCarNum(request.getCarNum());
        }

        return memberRepository.save(member);
    }
}
