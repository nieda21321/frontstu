package com.example.cashbook.controller.hashtag;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cashbook.dto.hashtag.HashtagDTO;
import com.example.cashbook.service.hashtag.HashtagService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hashtag")
public class HashtagController {
	
	private final HashtagService hashtagService;
	
	@GetMapping("/list")
	public ResponseEntity<List<HashtagDTO>> hashtagRankList(
			@RequestParam(required = true) Integer userId,
			@RequestParam String mode) {
		
		List<HashtagDTO> hashtagCntRankList =
				hashtagService.getHashtagCntRankList(userId, mode);
		
		return ResponseEntity.ok(hashtagCntRankList);
	}
}
