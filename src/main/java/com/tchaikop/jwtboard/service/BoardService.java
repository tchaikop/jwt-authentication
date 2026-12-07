package com.tchaikop.jwtboard.service;

import com.tchaikop.jwtboard.dto.BoardRequestDto;
import com.tchaikop.jwtboard.dto.BoardResponseDto;
import com.tchaikop.jwtboard.entity.Board;
import com.tchaikop.jwtboard.entity.SiteUser;
import com.tchaikop.jwtboard.repository.BoardRepository;
import com.tchaikop.jwtboard.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BoardService {

	private final BoardRepository boardRepository;
	private final UserRepository userRepository;

	@Transactional(readOnly = true)
	public List<BoardResponseDto> getList() {
		return boardRepository.findAll()
				.stream()
				.map(BoardResponseDto::new)
				.toList();
	}

	@Transactional(readOnly = true)
	public BoardResponseDto getDetail(Long id) {
		Board board = boardRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("글이 없네"));
		return new BoardResponseDto(board);
	}

	// 게시글 쓰기
	@Transactional
	public void create(BoardRequestDto bDto, String username) {
		SiteUser user = userRepository.findByUsername(username)
				.orElseThrow(() -> new IllegalArgumentException("회원이 없다"));

		Board board = new Board();
		board.setTitle(bDto.getTitle());
		board.setContent(bDto.getContent());
		board.setAuthor(user);

		boardRepository.save(board);
	}

	// 게시글 수정
	@Transactional
	public void update(Long id, BoardRequestDto bDto, String username) {
		Board board = boardRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("글이 없네"));

		if (board.getAuthor() == null || !board.getAuthor().getUsername().equals(username)) {
			throw new IllegalArgumentException("작성자만 수정 할 수 있다");
		}

		board.setTitle(bDto.getTitle());
		board.setContent(bDto.getContent());
	}

	// 게시글 삭제
	@Transactional
	public void delete(Long id, String username) {
		Board board = boardRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("글이 없네"));

		if (board.getAuthor() == null || !board.getAuthor().getUsername().equals(username)) {
			throw new IllegalArgumentException("작성자만 삭제 할 수 있다");
		}

		boardRepository.delete(board);
	}
}