package com.example.demo.service;

import org.springframework.stereotype.Service;

/**
 * 주문 관리 서비스
 *
 * ❌ 문제: UserService를 생성자 주입으로 받고 있음
 *    → UserService도 OrderService를 생성자 주입으로 받고 있음
 *    → 순환 참조 발생!
 */
@Service
public class OrderService {

    private final UserService userService;

    // 🚨 여기가 문제의 시작점
    public OrderService(UserService userService) {
        this.userService = userService;
        System.out.println("✅ OrderService 생성됨");
    }

    /**
     * 주문 생성 (사용자 검증 필요)
     */
    public String createOrder(Long userId, String product) {
        // 주문할 때 사용자 검증이 필요함
        if (userService.validateUser(userId)) {
            System.out.println("🛒 주문 생성: 사용자 " + userId + " - 상품 " + product);
            return "주문 완료";
        }
        return "주문 실패";
    }

    /**
     * 사용자별 주문 조회
     */
    public String getOrdersByUserId(Long userId) {
        System.out.println("📋 사용자 " + userId + "의 주문 목록 조회");
        return "주문 목록: [상품A, 상품B, 상품C]";
    }
}
