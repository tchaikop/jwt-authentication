package com.tchaikop.jwtboard.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardRequestDto {

	private String title;
	private String content;
}