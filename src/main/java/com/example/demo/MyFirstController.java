package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyFirstController {

    // 이 메서드 하나가 '하나의 기능'을 하는 객체의 일부가 됩니다.
    @GetMapping("/welcome")
    public String welcome() {
        return "백엔드 개발 환경 구축 성공!(JDK21)";
    }
}
