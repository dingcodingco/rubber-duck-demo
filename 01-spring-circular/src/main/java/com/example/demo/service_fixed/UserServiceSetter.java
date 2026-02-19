package com.example.demo.service_fixed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 해결 방법 2: Setter 주입
 *
 * ✅ 생성자 주입 대신 Setter 주입을 사용하면 순환 참조 회피 가능
 *
 * 원리:
 * 1. UserService 빈 생성 (orderService = null 상태)
 * 2. OrderService 빈 생성 (userService = null 상태)
 * 3. Setter로 상호 주입
 *
 * 장점:
 * - 순환 참조 해결
 * - Spring이 자동으로 처리
 *
 * 단점:
 * - 불변성(Immutability) 포기
 * - NullPointerException 위험 (초기화 전 호출 시)
 * - Spring 공식 문서는 생성자 주입을 권장
 */
@Service
public class UserServiceSetter {

    private OrderServiceSetter orderService;

    // 🎯 핵심: 생성자는 비어있음
    public UserServiceSetter() {
        System.out.println("✅ UserServiceSetter 생성됨 (orderService는 아직 null)");
    }

    // Setter 주입
    @Autowired
    public void setOrderService(OrderServiceSetter orderService) {
        this.orderService = orderService;
        System.out.println("🔗 UserServiceSetter에 OrderService 주입 완료");
    }

    public String getUserRecentOrders(Long userId) {
        if (orderService == null) {
            throw new IllegalStateException("OrderService가 아직 주입되지 않았습니다!");
        }
        System.out.println("📦 사용자 " + userId + "의 최근 주문 조회 중...");
        return orderService.getOrdersByUserId(userId);
    }

    public boolean validateUser(Long userId) {
        System.out.println("✅ 사용자 " + userId + " 검증 완료");
        return true;
    }
}
