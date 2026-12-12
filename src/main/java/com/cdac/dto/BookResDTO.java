package com.cdac.dto;

import com.cdac.enums.Category;
import com.cdac.enums.Status;

import jakarta.annotation.Nonnull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class BookResDTO {
	@Nonnull
	private Long id;
	@Nonnull
	private String title;
	@Nonnull
	private String author;
	@Nonnull
	private Double price;
	@Nonnull
	private Category category;
	@Nonnull
	private Long publisherid;
	@Nonnull
	private String publishername;
	@Nonnull
	private Status status;
	
}
