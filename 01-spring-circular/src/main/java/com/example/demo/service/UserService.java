package com.example.demo.service;

import org.springframework.stereotype.Service;

/**
 * 사용자 관리 서비스
 *
 * ❌ 문제: OrderService를 생성자 주입으로 받고 있음
 *    → OrderService도 UserService를 생성자 주입으로 받고 있음
 *    → 순환 참조 발생!
 */
@Service
public class UserService {

    private final OrderService orderService;

    // 🚨 여기가 문제의 시작점
    public UserService(OrderService orderService) {
        this.orderService = orderService;
        System.out.println("✅ UserService 생성됨");
    }

    /**
     * 사용자의 최근 주문 조회
     */
    public String getUserRecentOrders(Long userId) {
        System.out.println("📦 사용자 " + userId + "의 최근 주문 조회 중...");
        return orderService.getOrdersByUserId(userId);
    }

    /**
     * 사용자 검증
     */
    public boolean validateUser(Long userId) {
        System.out.println("✅ 사용자 " + userId + " 검증 완료");
        return true;
    }
}
