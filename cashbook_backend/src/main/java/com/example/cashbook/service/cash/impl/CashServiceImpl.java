package com.example.cashbook.service.cash.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cashbook.dto.cash.CashDTO;
import com.example.cashbook.dto.exception.CustomException;
import com.example.cashbook.dto.exception.ErrorCode;
import com.example.cashbook.dto.hashtag.HashtagDTO;
import com.example.cashbook.mapper.cash.CashMapper;
import com.example.cashbook.mapper.hashtag.HashtagMapper;
import com.example.cashbook.service.cash.CashService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CashServiceImpl implements CashService{
	
	private final CashMapper cashMapper;
	private final HashtagMapper hashtagMapper;

	/**
	 * 일별 총 수입 및 지출 리스트
	 */
	@Override
	public List<CashDTO> getDailyCashSummary(Integer userId, 
			String startDate, 
			String lastDate,
			String kind) {
		
		LocalDate startDt = null;
		LocalDate lastDt = null;
		
		if (startDate != null && !startDate.isEmpty()) {
			
			startDt = LocalDate.parse(startDate);
		} else {
	        // 시작일이 없으면 이번 달 1일로 설정
	        startDt = LocalDate.now().withDayOfMonth(1);
	    }
		
		if (lastDate != null && !lastDate.isEmpty()) {
			
			lastDt  = LocalDate.parse(lastDate);
		} else {
	        // 종료일이 없으면 다음 달 1일로 설정 (isBefore 조건을 위해)
	        lastDt = startDt.plusMonths(1);
	    }
		
		CashDTO cashDTO = new CashDTO();
		
		// 사용자
		if ( userId != null && userId != 0 ) {
			
			cashDTO.setUserId(userId);
			cashDTO.setStartDate(startDt);
			cashDTO.setLastDate(lastDt);
			cashDTO.setKind(kind);
		} else {
			
			throw new CustomException(ErrorCode.INVALID_USER);
		}
		
		// 수입 / 지출 
		List<CashDTO> dbList = new ArrayList<>();
		if (kind != null && !kind.isEmpty()) {
			
			dbList = cashMapper.dailyCashListByKind(cashDTO);
		} else {
			
			dbList = cashMapper.dailyCashList(cashDTO);
		}
		
		// 빈 날짜 채우기 로직 추가
	    // 시작일과 종료일 정보가 있어야만 날짜를 채울 수 있음
	    if (startDt != null && lastDt != null) {
	    	
	        List<CashDTO> fullList = new ArrayList<>();
	        
	        // 검색 효율을 위해 DB 결과를 Map으로 변환 (날짜 -> 데이터)
	        Map<LocalDate, CashDTO> dbDataMap = new HashMap<>();
	        
	        for (CashDTO item : dbList) {
	        	
	            dbDataMap.put(item.getCashDate(), item);
	        }

	        // 시작일부터 종료일(미만)까지 하루씩 증가하며 체크
	        for (LocalDate date = startDt; 
	        		date.isBefore(lastDt); 
	        		date = date.plusDays(1)) {
	            
	        	if (dbDataMap.containsKey(date)) {
	                
	        		// DB에 데이터가 있으면 그대로 추가
	                fullList.add(dbDataMap.get(date));
	            } else {
	                // DB에 데이터가 없으면 0으로 초기화된 객체 추가
	                CashDTO emptyData = new CashDTO();
	                emptyData.setCashDate(date);
	                emptyData.setIncome(0);      // 기본값 0
	                emptyData.setOutgo(0);       // 기본값 0
	                emptyData.setTotalMoney(0);  // 기본값 0
	                emptyData.setKind(kind);     // 현재 조회중인 kind 설정
	                fullList.add(emptyData);
	            }
	        }
	        return fullList;
	    }
	    
	    return dbList;
	}

	/**
	 * 일별 가계부 상세 정보 조회
	 */
	@Override
	public Map<String, Object> getDailyCashHashTagInfoDetail(Integer id, Integer userId, String selectDate) {
		
		LocalDate selectDt = null;
		
		if (selectDate != null && !selectDate.isEmpty()) {
			
			selectDt = LocalDate.parse(selectDate);
		} else {
			
			throw new CustomException(ErrorCode.INVALID_SEARCH_CONDITION);
		}
		
		Map<String, Object> dailyCashHashTagListMap = new HashMap<>();
		CashDTO cashDTO = new CashDTO();
		
		if ( userId != null && userId != 0 ) {
			
			cashDTO.setUserId(userId);
			cashDTO.setSelectDate(selectDt);
		} else {
			
			throw new CustomException(ErrorCode.INVALID_USER);
		}
		
		if (selectDate != null && !selectDate.isEmpty()) {
			
			List<CashDTO> cashDetails = cashMapper.cashInfoDetail(cashDTO);
			List<HashtagDTO> hashdetails = hashtagMapper.hashInfoDetail(id);
			dailyCashHashTagListMap.put("cashInfoDetail", cashDetails);
			dailyCashHashTagListMap.put("hashInfoDetail", hashdetails);
			
			return dailyCashHashTagListMap;
		}
		
		throw new CustomException(ErrorCode.INVALID_SEARCH_CONDITION);
	}

	/**
	 * 가계부 등록
	 */
	@Override
	public boolean registerCashHashtag(CashDTO cashDTO, HashtagDTO hashtagDTO) {
		
		// 1. cash 데이터를 먼저 넣습니다. 
	    // 위 XML 설정 덕분에 실행 후 cashDTO.getId()에 값이 생깁니다.
	    if (cashMapper.addCashData(cashDTO)) {
	        
	        // 2. 생성된 ID를 hashtagDTO에 세팅합니다. (이게 핵심!)
	        hashtagDTO.setId(cashDTO.getId());
	        
	        // 3. 해시태그를 저장합니다. 이제 ID가 null이 아니게 됩니다.
	        if (hashtagMapper.addHashtagData(hashtagDTO)) {
	            return true;
	        }
	    }
	    
	    throw new CustomException(ErrorCode.INVALID_INPUT);
	}
	
	/**
	 * 가계부 수정
	 */
	@Override
	public boolean updateCashHashtag(CashDTO updateCashDTO, HashtagDTO updateHashtagDTO, Integer id, Integer userId) {
		
		// 파라미터 검증
	    if (id == null || id == 0 || userId == null || userId == 0) {
	     
	    	throw new CustomException(ErrorCode.INVALID_USER);
	    }
		
	    updateCashDTO.setId(id);
	    updateCashDTO.setUserId(userId);
	    updateHashtagDTO.setId(id);
	    
	    if (cashMapper.modifyCashData(updateCashDTO) && 
	    		hashtagMapper.modifyHashtagData(updateHashtagDTO)) {
	    	
	        return true;
	    }
	    
	    throw new CustomException(ErrorCode.INVALID_INPUT);
	}

	/**
	 * 가계부 삭제
	 */
	@Override
	public boolean removeCashHashtag(Integer id, Integer userId) {
		
		if (id == null || id == 0 || userId == null || userId == 0) {
			
			throw new CustomException(ErrorCode.INVALID_USER);
	    }

	    CashDTO cashDTO = new CashDTO();
	    cashDTO.setId(id);
	    cashDTO.setUserId(userId);
	    
	    HashtagDTO hashtagDTO = new HashtagDTO();
	    hashtagDTO.setId(id);
	    
	    if (cashMapper.deleteCashData(cashDTO) 
	    		&& hashtagMapper.deleteHashtagData(id)) {
	    	
	    	return true;
	    } else {
	    	
	        throw new CustomException(ErrorCode.DATA_NOT_FOUND); 
	    }
	}
}
