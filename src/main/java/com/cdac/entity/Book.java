package com.cdac.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.cdac.enums.Category;
import com.cdac.enums.PublisherType;
import com.cdac.enums.Status;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="Book")
@Getter
@Setter
@RequiredArgsConstructor
@ToString
@NoArgsConstructor
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Nonnull
	private String title;
	@Nonnull
	private String author;
	@Nonnull
	private Double price;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	private Category category;
	
	@CreationTimestamp
	@Column(name="published_date")
	private LocalDate publishedDate;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	private Status status=Status.AVAILABLE;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "publisher_id")
	private Publisher publisher;
	
	
}
