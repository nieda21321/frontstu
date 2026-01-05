package com.example.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.domain.dto.Country;
import com.example.backend.service.CountryService;

import lombok.RequiredArgsConstructor;

@CrossOrigin
@RestController
@RequiredArgsConstructor
public class CountryController {
	
	private final CountryService countryService;
	
	@GetMapping("/one/{countryId}")
	public ResponseEntity<Country> one(@PathVariable int countryId) {
		
		Country c = countryService.getOne(countryId);
		if ( c == null ) {
			
			return ResponseEntity.status(400).body(null);
		} 
		
		return ResponseEntity.ok(c);
	}
	
	@GetMapping("/list/{currentPage}")
	public ResponseEntity<List<Country>> list(@PathVariable int currentPage) {
		
		final int ROW_PER_PAGE = 10;
		List<Country> list = countryService.getAll(ROW_PER_PAGE, currentPage);
		return ResponseEntity.ok(list);
	}
	
	@PostMapping("/add")
	public ResponseEntity<Country> add(@RequestBody Country c) {
		
		int row = countryService.add(c);
		if ( row != 1 ) {
			
			return ResponseEntity.status(500).body(null);
		}
		
		return ResponseEntity.ok(c);
	}
	
	@PatchMapping("/edit/{countryId}")
	public ResponseEntity<Country> edit(@RequestBody Country c) {
		
		int row = countryService.edit(c);
		if ( row != 1 ) {
			
			return ResponseEntity.status(500).body(null);
		}
		
		return ResponseEntity.ok(c);
	}
	 
	
	@DeleteMapping("/remove/{countryId}")
	public ResponseEntity<String> remove(@PathVariable int countryId) {
		
		int row = countryService.remove(countryId);
		if ( row != 1 ) {
			
			return ResponseEntity.status(500).body(countryId + "번 삭제 실패");
		}
		
		return ResponseEntity.ok(countryId + "번 삭제 성공");
	}
}
