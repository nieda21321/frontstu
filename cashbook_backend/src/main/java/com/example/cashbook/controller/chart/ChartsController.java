package com.example.cashbook.controller.chart;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cashbook.dto.charts.ChartsDTO;
import com.example.cashbook.service.charts.ChartsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/charts")
public class ChartsController {
	
	private final ChartsService chartsService; 
	
	/**
	 * 가입자 통계 차트
	 * @return
	 */
	@GetMapping("/users")
	public ResponseEntity<List<ChartsDTO>> userStats(
			@RequestParam String startDate,
			@RequestParam String lastDate,
			@RequestParam String mode) {
		
		List<ChartsDTO> userSignUpStatsList =
				chartsService.getUserSignUpStats(startDate, lastDate, mode);
		
		return ResponseEntity.ok(userSignUpStatsList);
	}
	
	/**
	 * 월별 재무 통계
	 * @return
	 */
	@GetMapping("/cash")
	public ResponseEntity<List<ChartsDTO>> cashStats(
			@RequestParam String startDate,
			@RequestParam String lastDate) {
		
		List<ChartsDTO> finacialStatsByMonthlyList =
				chartsService.getFinacialStatsByMonthly(startDate, lastDate);
		
		return ResponseEntity.ok(finacialStatsByMonthlyList);
	}
	
	/**
	 * 해시태그 태그명별 전체 순위
	 * @return
	 */
	@GetMapping("/hashTag/tagName")
	public ResponseEntity<List<ChartsDTO>> getTagNameStats() {
		
		List<ChartsDTO> hashtagstatsByTagNameList =
				chartsService.getHashtagStatsByTagName();
		
	    return ResponseEntity.ok(hashtagstatsByTagNameList);
	}

	/**
	 * 해시태그 날짜별 (월별/연별)
	 * @return
	 */
	@GetMapping("/hashTag/monthly")
	public ResponseEntity<List<ChartsDTO>> getMonthlyStats(
	        @RequestParam(required = false) String startDate,
	        @RequestParam(required = false) String lastDate,
	        @RequestParam(defaultValue = "monthly") String mode) {
		
		List<ChartsDTO> hashtagStatsByMonthlyList =
				chartsService.getHashtagStatsByMonthly(startDate, lastDate, mode);
		
	    return ResponseEntity.ok(hashtagStatsByMonthlyList);
	}

	/**
	 * 해시태그 재무 통계 (수입, 지출)
	 * @return
	 */
	@GetMapping("/hashTag/financial")
	public ResponseEntity<List<ChartsDTO>> getFinancialStats(
	        @RequestParam(required = false) String startDate,
	        @RequestParam(required = false) String lastDate,
	        @RequestParam(defaultValue = "지출") String kind) {
		
		List<ChartsDTO> hashtagStatsByFinancialList =
				chartsService.getHashtagStatsByFinancial(startDate, lastDate, kind);
		
	    return ResponseEntity.ok(hashtagStatsByFinancialList);
	}
}
