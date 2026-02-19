package com.example.demo.service_fixed;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 해결 방법 2: Setter 주입
 *
 * ✅ OrderService 쪽도 Setter 주입 사용
 */
@Service
public class OrderServiceSetter {

    private UserServiceSetter userService;

    public OrderServiceSetter() {
        System.out.println("✅ OrderServiceSetter 생성됨 (userService는 아직 null)");
    }

    @Autowired
    public void setUserService(UserServiceSetter userService) {
        this.userService = userService;
        System.out.println("🔗 OrderServiceSetter에 UserService 주입 완료");
    }

    public String createOrder(Long userId, String product) {
        if (userService == null) {
            throw new IllegalStateException("UserService가 아직 주입되지 않았습니다!");
        }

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
