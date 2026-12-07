package com.tchaikop.jwtboard.dto;

import com.tchaikop.jwtboard.entity.Board;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class BoardResponseDto {
	
	private Long id;
	
	private String title;
	private String content;
	private String author;
	
	public BoardResponseDto(Board board) {
		this.id = board.getId();
		this.title = board.getTitle();
		this.content = board.getContent();
		this.author = board.getAuthor().getUsername();
	
	}

}
