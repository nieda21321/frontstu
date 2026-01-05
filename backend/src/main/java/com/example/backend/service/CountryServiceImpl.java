package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.domain.dto.Country;
import com.example.backend.form.dto.Pageable;
import com.example.backend.mapper.CountryMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService{
	
	private final CountryMapper countryMapper;

	@Override
	public Country getOne(int key) {
		
		return countryMapper.selectOne(key);
	}

	@Override
	public List<Country> getAll(int rowPerPage, int currentPage) {
		
		Pageable pageable = new Pageable(rowPerPage, currentPage);
		return countryMapper.selectAll(pageable);
	}

	@Override
	public int add(Country c) {
		return countryMapper.insert(c);
	}

	@Override
	public int edit(Country c) {
		return countryMapper.update(c);
	}

	@Override
	public int remove(int key) {
		return countryMapper.delete(key);
	}
}
