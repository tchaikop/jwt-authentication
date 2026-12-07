package com.tchaikop.jwtboard.controller;

import com.tchaikop.jwtboard.dto.BoardRequestDto;
import com.tchaikop.jwtboard.dto.BoardResponseDto;
import com.tchaikop.jwtboard.service.BoardService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/board")
public class BoardController {

	private final BoardService boardService;

	// 게시글 전체 목록 보기
	@GetMapping("/list")
	public List<BoardResponseDto> getList() {
		return boardService.getList();
	}

	// 게시글 상세보기
	@GetMapping("/{id}")
	public BoardResponseDto getDetail(@PathVariable("id") Long id) {
		return boardService.getDetail(id);
	}

	// 게시글 작성
	@PostMapping
	public ResponseEntity<Void> create(@RequestBody BoardRequestDto requestDto, Authentication authentication) {
		String username = extractUsername(authentication);
		boardService.create(requestDto, username);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	// 게시글 수정
	@PutMapping("/{id}")
	public ResponseEntity<Void> update(
			@PathVariable("id") Long id,
			@RequestBody BoardRequestDto requestDto,
			Authentication authentication) {
		String username = extractUsername(authentication);
		boardService.update(id, requestDto, username);
		return ResponseEntity.ok().build();
	}

	// 게시글 삭제
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id, Authentication authentication) {
		String username = extractUsername(authentication);
		boardService.delete(id, username);
		return ResponseEntity.noContent().build();
	}

	private String extractUsername(Authentication authentication) {
		if (authentication == null || authentication.getName() == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요해");
		}
		return authentication.getName();
	}
}