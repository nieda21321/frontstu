package com.example.cashbook.service.cash;

import java.util.List;
import java.util.Map;

import com.example.cashbook.dto.cash.CashDTO;
import com.example.cashbook.dto.hashtag.HashtagDTO;

public interface CashService {
	
	// 일별 총 수입 및 지출 리스트
	List<CashDTO> getDailyCashSummary(Integer userId, 
										String startDate, 
										String lastDate,
										String kind);
	
	// 일별 가계부 상세 정보 조회
	Map<String, Object> getDailyCashHashTagInfoDetail(Integer id,Integer userId, String selectDate);
	
	// 가계부 등록
	boolean registerCashHashtag(CashDTO cashDTO, HashtagDTO hashtagDTO);
	
	// 가계부 수정
	boolean updateCashHashtag(CashDTO updateCashDTO, HashtagDTO updateHashtagDTO, Integer id, Integer userId);

	// 가계부 삭제
	boolean removeCashHashtag(Integer id, Integer userId);
}
