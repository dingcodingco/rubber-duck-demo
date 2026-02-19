package com.example.demo.service_fixed;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 해결 방법 1: @Lazy 어노테이션
 *
 * ✅ @Lazy를 사용하면 실제로 메서드가 호출될 때까지 빈 생성을 지연시킴
 *
 * 장점:
 * - 코드 변경 최소화
 * - 생성자 주입 유지 가능
 *
 * 단점:
 * - 근본적인 설계 문제는 해결하지 못함
 * - 런타임에 프록시 객체가 생성되어 약간의 오버헤드 발생
 */
@Service
public class UserServiceLazy {

    private final OrderServiceLazy orderService;

    // 🎯 핵심: @Lazy 어노테이션 추가
    public UserServiceLazy(@Lazy OrderServiceLazy orderService) {
        this.orderService = orderService;
        System.out.println("✅ UserServiceLazy 생성됨 (OrderService는 아직 프록시 상태)");
    }

    public String getUserRecentOrders(Long userId) {
        System.out.println("📦 사용자 " + userId + "의 최근 주문 조회 중...");
        // 이 시점에 실제 OrderService 빈이 생성됨
        return orderService.getOrdersByUserId(userId);
    }

    public boolean validateUser(Long userId) {
        System.out.println("✅ 사용자 " + userId + " 검증 완료");
        return true;
    }
}
