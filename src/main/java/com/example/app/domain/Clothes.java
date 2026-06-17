package com.example.app.domain;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Clothes {

	private Integer id;
	private Brand brand;
	private Category category;
	private String color;
	private String memo;
	private LocalDateTime registered;

}
