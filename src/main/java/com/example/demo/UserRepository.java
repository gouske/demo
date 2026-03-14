package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// <엔티티 타입, ID 타입>을 지정함
public interface UserRepository extends JpaRepository<User, Long> {
    // 기본적으로 save(), findAll(), findById() 등을 제공함
}
