package com.tchaikop.jwtboard.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tchaikop.jwtboard.dto.LoginRequestDto;
import com.tchaikop.jwtboard.dto.LoginResponseDto;
import com.tchaikop.jwtboard.dto.SignupRequestDto;
import com.tchaikop.jwtboard.security.JWTUtil;
import com.tchaikop.jwtboard.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;

	// 회원가입 요청
	@PostMapping("/signup")
	public ResponseEntity<String> signup(@Valid @RequestBody SignupRequestDto sdto) {
		userService.signup(sdto.getUsername(), sdto.getPassword());
		return ResponseEntity.ok("회원가입 성공");
	}

	// 로그인 요청
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDto loginDto) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							loginDto.getUsername(),
							loginDto.getPassword()));

			
			//아이디와 비번 인증에 성공한 사용자를 조회
			String username = authentication.getName();

			String role = authentication.getAuthorities()
					.iterator().next().getAuthority()
					.replace("ROLE_", "");  //ROLE_문자열 제거하고 USER만 가져오기
			//인증 후 권한 부여
			String token = jwtUtil.createToken(username, role);

			return ResponseEntity.ok(
					new LoginResponseDto(token, username));

		} catch (Exception e) {
			return ResponseEntity.status(401)
					.body("아이디 또는 비밀번호가 올바르지 않습니다.");
		}
	}
	
	@GetMapping("/me")
	public ResponseEntity<?> getMe(Authentication authentication){
		return ResponseEntity.ok(
				Map.of("username",authentication.getName())
				);
	}

}