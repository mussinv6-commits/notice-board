package com.example.demo.controller;

import com.example.demo.entity.Discount;
import com.example.demo.entity.SellerMember;
import com.example.demo.repository.DiscountRepository;
import com.example.demo.repository.SellerMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/discounts")
@CrossOrigin(origins = "*") // 프론트 연동 허용
public class DiscountController {

    @Autowired
    private DiscountRepository discountRepository;

    @Autowired
    private SellerMemberRepository sellerMemberRepository;

    // 상인이 차량에 할인을 등록하는 API
    @PostMapping("/register")
    public ResponseEntity<?> registerDiscount(@RequestBody Map<String, String> request) {
        try {
            Integer shopUserId = Integer.parseInt(request.get("shopUserId"));
            String plate = request.get("plate");
            String discountType = request.get("discountType");

            Optional<SellerMember> shopUserOpt = sellerMemberRepository.findById(shopUserId);
            if (shopUserOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("상인 정보를 찾을 수 없습니다.");
            }
            
            // 등록자가 상인 권한인지 체크
            SellerMember shopUser = shopUserOpt.get();
            if (shopUser.getAuth() != 2 && shopUser.getAuth() != 1) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("상인 회원만 할인 등록이 가능합니다.");
            }

            Discount discount = new Discount(shopUser, plate, discountType, LocalDateTime.now());
            Discount savedDiscount = discountRepository.save(discount);
            
            return ResponseEntity.ok(savedDiscount);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("할인 등록 중 오류 발생: " + e.getMessage());
        }
    }

    // 특정 차량의 할인 내역 조회 (정산기 등에서 사용)
    @GetMapping("/car")
    public ResponseEntity<?> getCarDiscounts(@RequestParam String plate) {
        List<Discount> discounts = discountRepository.findByPlate(plate);
        return ResponseEntity.ok(discounts);
    }
}
