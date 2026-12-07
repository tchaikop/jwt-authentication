package com.tchaikop.jwtboard.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JWTAuthenticationFilter extends OncePerRequestFilter {

	private final JWTUtil jwtUtil;
	private final CustomUserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain) throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);

			try {
				String username = jwtUtil.getUsername(token);
				
				//토믄 검증(위조 여부확인)후에 username 추출->
				//위조 확인후에 명부에서 직원 정보 찾기
				
				//오늘 출입 허가 명단에 이름을 올리는 작업

				if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
					UserDetails userDetails = userDetailsService.loadUserByUsername(username);
					
					

					UsernamePasswordAuthenticationToken authentication =
							new UsernamePasswordAuthenticationToken(
									userDetails,
									null,
									userDetails.getAuthorities());

					SecurityContextHolder.getContext().setAuthentication(authentication);
				}
			} catch (Exception e) { //불량 출입증=>출입 허가 없이 초기화
				// 토큰이 만료되었거나 유효하지 않은 경우 인증 없이 다음 필터로 진행
				SecurityContextHolder.clearContext();
			}
		}
			//검사 끝났으니 다음 컨트롤러 요청으로 보내기
		filterChain.doFilter(request, response);
	}

}