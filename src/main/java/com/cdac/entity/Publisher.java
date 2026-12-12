package com.cdac.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.cdac.enums.PublisherType;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="Publisher")
@Setter
@Getter
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Publisher {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Nonnull
	@Column(nullable = false,unique = true)
	private String name;
	@Nonnull
	@Column(nullable = false,unique = true)
	private String email;
	@Nonnull
	private String country;
	@Nonnull
	@Enumerated(EnumType.STRING)
	private PublisherType publisherType;
	
	@CreationTimestamp
	private LocalDate establishedDate;
	
}
