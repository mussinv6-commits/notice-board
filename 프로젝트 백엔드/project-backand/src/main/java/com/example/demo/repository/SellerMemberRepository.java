package com.example.demo.repository;

import com.example.demo.entity.SellerMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SellerMemberRepository extends JpaRepository<SellerMember, Integer> {
    Optional<SellerMember> findBySellerLogin(String sellerLogin);
}
