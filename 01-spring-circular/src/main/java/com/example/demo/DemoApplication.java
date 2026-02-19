package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 🦆 러버덕 디버깅 데모: Spring Boot 순환 참조
 *
 * 이 애플리케이션을 실행하면 BeanCurrentlyInCreationException이 발생합니다.
 *
 * 실행 방법:
 * mvn spring-boot:run
 *
 * 또는:
 * ./mvnw spring-boot:run
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
