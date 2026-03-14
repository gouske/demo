package com.example.demo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // 이 클래스를 DB 테이블과 매핑함
@Getter // 직접 getName() 등을 만들 필요가 없어집니다.
@NoArgsConstructor
@Table(name = "users") // 테이블 이름을 "users"로 지정
public class User {

    @Id // 기본키(PK) 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 번호 자동 증가 (Auto Increment)
    private Long id;

    @Column(nullable = false) // 필수값 지정
    private String name;

    private String email;

    // JPA를 위한 기본 생성자 (필수)
//    public User() {}

    // 데이터 저장용 생성자
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getter (캡슐화된 데이터를 꺼내는 통로)
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    // User.java 내부 추가
    public void updateName(String name) {
        this.name = name;
    }
}
