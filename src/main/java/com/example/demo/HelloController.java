package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional; // 중요
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController // 1. 이 클래스는 외부 요청을 받는 '문지기' 객체입니다.
public class HelloController {

    // 2. 캡슐화: 데이터(greeting)를 private으로 숨겨 보호합니다.
//    private final String greeting = "안녕하세요, ";

    @GetMapping("/hello") // 3. 외부와 소통하는 통로(추상화된 인터페이스 역할)
    public String sayHello(@RequestParam(value = "name", defaultValue = "개발자") String name) {
        // 내부 로직은 외부에서 알 필요가 없습니다. 결과만 돌려줍니다.
//        return greeting + name + "님! 서버가 잘 작동 중입니다.(JDK21)";
        return "안녕하세요, " + name + "님! 서버가 잘 작동 중입니다.(JDK21)";
    }

    @Autowired // 스프링이 만든 UserRepository 객체를 자동으로 주입함
    private UserRepository userRepository;

    // 유저 생성 API: /add?name=홍길동&email=test@test.com
    @GetMapping("/add")
    public String addUser(@RequestParam String name, @RequestParam String email) {
        User newUser = new User(name, email);
        userRepository.save(newUser); // DB에 저장
        return name + "님이 저장되었습니다.";
    }

    // 유저 목록 조회 API: /users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll(); // DB의 모든 데이터 조회
    }

    // 1. 데이터 수정 API: /update?id=1&name=새이름
    @GetMapping("/update")
    @Transactional // 수정 작업에는 반드시 붙여야 함 (Dirty Checking 활성화)
    public String updateUser(@RequestParam Long id, @RequestParam String name) {
        // ID로 기존 유저를 찾음 (없으면 에러 발생)
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 유저가 없습니다. id=" + id));

        // 객체의 값만 변경 -> @Transactional에 의해 DB에 자동 반영됨
        user.updateName(name);

        return id + "번 유저의 이름을 " + name + "(으)로 변경했습니다.";
    }

    // 2. 데이터 삭제 API: /delete?id=1
    @GetMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userRepository.deleteById(id); // ID로 즉시 삭제
        return id + "번 유저를 삭제했습니다.";
    }
}
