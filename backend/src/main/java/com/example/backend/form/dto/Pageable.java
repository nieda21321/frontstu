package com.example.backend.form.dto;

import lombok.Getter;

@Getter
public class Pageable {
	
	private int rowPerPage;
	private int currentPage;
	private int beginRow;
	
	public Pageable(int rowPerPage, int currentPage) {
		
		this.rowPerPage = rowPerPage;
		this.currentPage = currentPage;
		this.beginRow = (this.currentPage - 1) * this.rowPerPage;
	}
}
