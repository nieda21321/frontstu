package com.example.cashbook.controller.cash;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cashbook.dto.cash.CashDTO;
import com.example.cashbook.dto.hashtag.HashtagDTO;
import com.example.cashbook.service.cash.CashService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cash")
public class CashController {
	
	private final CashService cashService;
	private final ObjectMapper objectMapper;
	
	/**
	 * 월별 캘린더에 수입/지출 표시
	 * @return
	 */
	@GetMapping("/calendar")
	public ResponseEntity<List<CashDTO>> cashCalendar(
			@RequestParam(required = true) Integer userId,
	        @RequestParam(required = false) String startDate,
	        @RequestParam(required = false) String lastDate,
	        @RequestParam(required = false, defaultValue = "") String kind) {

	    List<CashDTO> dailyCashSummaryList =
	            cashService.getDailyCashSummary(userId, startDate, lastDate, kind);

	    return ResponseEntity.ok(dailyCashSummaryList);
	}
	

	/**
	 * 일별 가계부 상세조회
	 * @return
	 */
	@GetMapping("/list")
	public ResponseEntity<Map<String, Object>> cashList(
			@RequestParam(required = true) Integer id,
			@RequestParam(required = true) Integer userId,
	        @RequestParam(required = true) String selectDate) {
		
		Map<String, Object> cashHashInfoMap 
		= cashService.getDailyCashHashTagInfoDetail(id, userId, selectDate);
				
		return ResponseEntity.ok(cashHashInfoMap);
	}
	
	/**
	 * 수입/지출 등록
	 * @return
	 */
	@PostMapping("/addCash")
	public ResponseEntity<String> addCash(
			@RequestBody Map<String, Object> params) {
		
		// JSON 데이터를 Map으로 받아서 각각 변환
	    CashDTO cashDTO = objectMapper.convertValue(params.get("cashDTO"), CashDTO.class);
	    HashtagDTO hashtagDTO = objectMapper.convertValue(params.get("hashtagDTO"), HashtagDTO.class);
		
		cashService.registerCashHashtag(cashDTO, hashtagDTO);
		
		return ResponseEntity.ok("등록 성공");
	}
	
	/**
	 * 수정시에는 PutMapping 주소 {id} 붙인것이 관례
	 * 가계부 수정
	 * @return
	 */
	@PutMapping("/edit/{id}")
	public ResponseEntity<String> edit(
			@PathVariable Integer id,
	        @RequestParam Integer userId,
	        @RequestBody Map<String, Object> params) {
		
		// JSON 데이터를 Map으로 받아서 각각 변환
	    CashDTO updateCashDTO = objectMapper.convertValue(params.get("cashDTO"), CashDTO.class);
	    HashtagDTO hashtagDTO = objectMapper.convertValue(params.get("hashtagDTO"), HashtagDTO.class);
		
		cashService.updateCashHashtag(updateCashDTO, hashtagDTO, id, userId);
		
		return ResponseEntity.ok("수정 성공");
	}
	
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> remove(
			@PathVariable Integer id,
			@RequestParam Integer userId) {
		
		cashService.removeCashHashtag(id, userId);
		
		return ResponseEntity.ok("삭제 성공");
	}
}
