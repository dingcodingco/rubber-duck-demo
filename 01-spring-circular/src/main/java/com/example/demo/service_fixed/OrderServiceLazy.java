package com.example.demo.service_fixed;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 해결 방법 1: @Lazy 어노테이션
 *
 * ✅ OrderService 쪽에도 @Lazy 적용
 */
@Service
public class OrderServiceLazy {

    private final UserServiceLazy userService;

    public OrderServiceLazy(@Lazy UserServiceLazy userService) {
        this.userService = userService;
        System.out.println("✅ OrderServiceLazy 생성됨 (UserService는 아직 프록시 상태)");
    }

    public String createOrder(Long userId, String product) {
        // 이 시점에 실제 UserService 빈이 생성됨
        if (userService.validateUser(userId)) {
            System.out.println("🛒 주문 생성: 사용자 " + userId + " - 상품 " + product);
            return "주문 완료";
        }
        return "주문 실패";
    }

    public String getOrdersByUserId(Long userId) {
        System.out.println("📋 사용자 " + userId + "의 주문 목록 조회");
        return "주문 목록: [상품A, 상품B, 상품C]";
    }
}
