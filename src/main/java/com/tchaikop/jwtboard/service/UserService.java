package com.tchaikop.jwtboard.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tchaikop.jwtboard.entity.SiteUser;
import com.tchaikop.jwtboard.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	//회원가입 메소드
	
	public void signup(String username, String password) {
		if(userRepository.existsByUsername(username)) {
			//임 사용중인 아이디를 확인->true->임 해당 아이디가 존재
			throw new IllegalArgumentException("이미 사용중인 아이디");
		}
		SiteUser user = new SiteUser();
		user.setUsername(username);
		
		user.setPassword(passwordEncoder.encode(password));
		
		user.setRole("USER");  //회원권한 추가(user, admin)
		
		userRepository.save(user);
	}

}
