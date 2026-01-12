package com.example.cashbook.mapper.charts;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.cashbook.dto.charts.ChartsDTO;

@Mapper
public interface ChartsMapper {
	
	// 가입자 수 막대 차트 ( 일별, 월별 )
	List<ChartsDTO> signUpStats(ChartsDTO chartsDTO);
	
	// 월 재무 통계 막대 차트 ( 수입, 지출, 순수익 )
	List<ChartsDTO> monthlyFinancialStats(ChartsDTO chartsDTO);
	
	// hashtag 태그명별 통계 순위 막대 차트
	List<ChartsDTO> tagNameStats();
	
	// hashtag 날짜별 통계 순위 막대 차트 ( 월별, 연도별 )
	List<ChartsDTO> monthlyHashtagStats(ChartsDTO chartsDTO);
	
	// hashtag 재무 차트 ( 수입, 지출 )
	List<ChartsDTO> financialHashtagStats(ChartsDTO chartsDTO);
}
