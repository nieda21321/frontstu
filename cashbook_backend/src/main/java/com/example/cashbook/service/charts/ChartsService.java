package com.example.cashbook.service.charts;

import java.util.List;

import com.example.cashbook.dto.charts.ChartsDTO;

public interface ChartsService {
	
	// 가입자 통계
	List<ChartsDTO> getUserSignUpStats(String startDate, String lastDate, String mode);
	
	// 재무 통계
	List<ChartsDTO> getFinacialStatsByMonthly(String startDate, String lastDate);
	
	// 해시태그 태그명별 통계
	List<ChartsDTO> getHashtagStatsByTagName();
	
	// 해시태그 날짜별 통계
	List<ChartsDTO> getHashtagStatsByMonthly(String startDate, String lastDate, String mode);
	
	// 해시태그 재무 통계
	List<ChartsDTO> getHashtagStatsByFinancial(String startDate, String lastDate, String kind);
}
