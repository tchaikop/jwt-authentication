package com.tchaikop.jwtboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tchaikop.jwtboard.entity.SiteUser;



public interface UserRepository extends JpaRepository<SiteUser, Long> {

	Optional<SiteUser> findByUsername(String username);

	boolean existsByUsername(String username); // 아이디 중복 여부 확인

}