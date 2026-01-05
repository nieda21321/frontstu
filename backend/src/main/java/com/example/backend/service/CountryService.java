package com.example.backend.service;

import java.util.List;

import com.example.backend.domain.dto.Country;

public interface CountryService {
	
	Country getOne(int key);
	List<Country> getAll(int rowPerPage, int currentPage);
	int add(Country c);
	int edit(Country c);
	int remove(int key);
}
