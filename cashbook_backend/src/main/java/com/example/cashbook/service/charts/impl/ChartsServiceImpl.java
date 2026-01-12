package com.example.cashbook.service.charts.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cashbook.dto.charts.ChartsDTO;
import com.example.cashbook.mapper.charts.ChartsMapper;
import com.example.cashbook.service.charts.ChartsService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ChartsServiceImpl implements ChartsService{
	
	private final ChartsMapper chartsMapper;

	/**
	 * 가입자 통계
	 */
	@Override
	public List<ChartsDTO> getUserSignUpStats(String startDate, String lastDate, String mode) {
		
		// 날짜 파싱 및 기본값 설정
	    LocalDate startDt = (startDate != null && !startDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 당월의 1일기준으로 스타트
	    					// ex) 2026-01-09 : 2026-01-01
	                        ? LocalDate.parse(startDate) : LocalDate.now().withDayOfMonth(1);
	    LocalDate lastDt = (lastDate != null && !lastDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 다음달 1일로 넘어감
	    					// ex) 2026-01-11 : 2026-02-01 ( startDt + 1 )
	                        ? LocalDate.parse(lastDate) : startDt.plusMonths(1);
	    
	    ChartsDTO chartsDTO = new ChartsDTO();
	    chartsDTO.setStartDate(startDt);
	    chartsDTO.setLastDate(lastDt);
	    // 'daily' 또는 'monthly'
	    chartsDTO.setMode(mode); 
	    
	    // DB 조회 ( userCreateDate, userCreateDatCnt 값이 나오는데.. )
	    List<ChartsDTO> dbList = chartsMapper.signUpStats(chartsDTO);
	    
	    // 빈 데이터 채우기 로직
	    List<ChartsDTO> fullList = new ArrayList<>();
	    
	    if (mode.equals("monthly")) {
	        // 월별 로직 
	        Map<String, ChartsDTO> dbDataMap = new HashMap<>();
	        for (ChartsDTO item : dbList) {
	            
	        	// 예를들어 2026-01, 해당 포함 객체 들어감.
	        	// getUserCreateDate는 String임
	        	dbDataMap.put(item.getUserCreateDate(), item);
	        }

	        // 시작 월부터 종료 월까지 한 달씩 증가
	        for (LocalDate date = startDt.withDayOfMonth(1); 
	        		date.isBefore(lastDt); 
	        		date = date.plusMonths(1)) {
	            
	        	// 현재 루프의 날짜를 DB 데이터의 Key 형식("yyyy-MM")으로 변환
	            String key = date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
	           
	            if (dbDataMap.containsKey(key)) {
	                
	            	// DB에 데이터가 있으면 Map에서 꺼내서 추가
	                fullList.add(dbDataMap.get(key));
	            } else {
	                
	            	// DB에 데이터가 없으면 0으로 초기화해서 추가
	                ChartsDTO emptyData = new ChartsDTO();
	                emptyData.setUserCreateDate(key); // "2026-01" 세팅
	                emptyData.setUserCreateDateCnt(0);
	                fullList.add(emptyData);
	            }
	            
	        }
	    } else {
	        // 일별 로직
	        Map<String, ChartsDTO> dbDataMap = new HashMap<>();
	        for (ChartsDTO item : dbList) {
	        	
	            dbDataMap.put(item.getUserCreateDate(), item);
	        }

	        // 하루씩 증가하며 루프
	        for (LocalDate date = startDt; 
	        		date.isBefore(lastDt);
	        		date = date.plusDays(1)) {
	            
	            String key = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	            
	            if (dbDataMap.containsKey(key)) {
	            	
	                fullList.add(dbDataMap.get(key));
	            } else {
	            	
	                ChartsDTO emptyData = new ChartsDTO();
	                emptyData.setUserCreateDate(key);
	                emptyData.setUserCreateDateCnt(0);
	                fullList.add(emptyData);
	            }
	        }
	    }
	    return fullList;
	}

	/**
	 * 재무 통계
	 */
	@Override
	public List<ChartsDTO> getFinacialStatsByMonthly(String startDate, String lastDate) {
		
		// 날짜 파싱 및 기본값 설정
	    LocalDate startDt = (startDate != null && !startDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 당월의 1일기준으로 스타트
	    					// ex) 2026-01-09 : 2026-01-01
	                        ? LocalDate.parse(startDate) : LocalDate.now().withDayOfMonth(1);
	    LocalDate lastDt = (lastDate != null && !lastDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 다음달 1일로 넘어감
	    					// ex) 2026-01-11 : 2026-02-01 ( startDt + 1 )
	                        ? LocalDate.parse(lastDate) : startDt.plusMonths(1);
	    
	    ChartsDTO chartsDTO = new ChartsDTO();
	    chartsDTO.setStartDate(startDt);
	    chartsDTO.setLastDate(lastDt);
	    
	    // DB 조회 ( cashDate, incomeMoneySum, outgoMoneySum, netProfitMoneySum 값이 나오는데.. )
	    List<ChartsDTO> dbList = chartsMapper.monthlyFinancialStats(chartsDTO);
	    
	    // 빈 데이터 채우기 로직
	    List<ChartsDTO> fullList = new ArrayList<>();
	    
	    // 일별 로직
	    Map<String, ChartsDTO> dbDataMap = new HashMap<>();
	    for (ChartsDTO item : dbList) {
	    	
	    	// cashDate도 String으로 처리해버렸음 어차피 통계에서 출력하는 문자열임
	        dbDataMap.put(item.getCashDate(), item);
	    }

	    // 하루씩 증가하며 루프
	    for (LocalDate date = startDt; 
	    		date.isBefore(lastDt);
	    		date = date.plusDays(1)) {
	        
	        String key = date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
	        
	        if (dbDataMap.containsKey(key)) {
	        	
	            fullList.add(dbDataMap.get(key));
	        } else {
	        	
	            ChartsDTO emptyData = new ChartsDTO();
	            emptyData.setCashDate(key);
	            emptyData.setIncomeMoneySum(0);
	            emptyData.setOutgoMoneySum(0);
	            emptyData.setNetProfitMoneySum(0);
	            fullList.add(emptyData);
	        }
	    }
	    return fullList;
	}

	/**
	 * 해시태그 태그명별 통계
	 */
	@Override
	public List<ChartsDTO> getHashtagStatsByTagName() {
		
		return chartsMapper.tagNameStats();
	}

	/**
	 * 해시태그 날짜별 통계
	 */
	@Override
	public List<ChartsDTO> getHashtagStatsByMonthly(String startDate, 
			String lastDate, 
			String mode) {
		
		// 날짜 파싱 및 기본값 설정
	    LocalDate startDt = (startDate != null && !startDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 당월의 1일기준으로 스타트
	    					// ex) 2026-01-09 : 2026-01-01
	                        ? LocalDate.parse(startDate) : LocalDate.now().withDayOfMonth(1);
	    LocalDate lastDt = (lastDate != null && !lastDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 다음달 1일로 넘어감
	    					// ex) 2026-01-11 : 2026-02-01 ( startDt + 1 )
	                        ? LocalDate.parse(lastDate) : startDt.plusMonths(1);
	    
	    ChartsDTO chartsDTO = new ChartsDTO();
	    chartsDTO.setStartDate(startDt);
	    chartsDTO.setLastDate(lastDt);
	    // 'daily' 또는 'monthly'
	    chartsDTO.setMode(mode); 
	    
	    // DB 조회 ( cashDate, tagNameCnt 값으로 이루어진 객체 )
	    List<ChartsDTO> dbList = chartsMapper.monthlyHashtagStats(chartsDTO);
	    
	    // 빈 데이터 채우기 로직
	    List<ChartsDTO> fullList = new ArrayList<>();
	    
	    if (mode.equals("monthly")) {
	        // 월별 로직 
	        Map<String, ChartsDTO> dbDataMap = new HashMap<>();
	        for (ChartsDTO item : dbList) {
	            
	        	// 예를들어 2026-01, 해당 포함 객체 들어감.
	        	// getCashDate는 String임
	        	dbDataMap.put(item.getCashDate(), item);
	        }

	        // 시작 월부터 종료 월까지 한 달씩 증가
	        for (LocalDate date = startDt.withDayOfMonth(1); 
	        		date.isBefore(lastDt); 
	        		date = date.plusMonths(1)) {
	            
	        	// 현재 루프의 날짜를 DB 데이터의 Key 형식("yyyy-MM")으로 변환
	            String key = date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
	           
	            if (dbDataMap.containsKey(key)) {
	                
	            	// DB에 데이터가 있으면 Map에서 꺼내서 추가
	                fullList.add(dbDataMap.get(key));
	            } else {
	                
	            	// DB에 데이터가 없으면 0으로 초기화해서 추가
	                ChartsDTO emptyData = new ChartsDTO();
	                emptyData.setCashDate(key); // "2026-01" 세팅
	                emptyData.setTagNameCnt(0);
	                fullList.add(emptyData);
	            }
	            
	        }
	    } else {
	        // 연도별 로직
	        Map<String, ChartsDTO> dbDataMap = new HashMap<>();
	        for (ChartsDTO item : dbList) {
	        	
	            dbDataMap.put(item.getCashDate(), item);
	        }

	        // 하루씩 증가하며 루프
	        for (LocalDate date = startDt.withDayOfYear(1); 
	        		date.isBefore(lastDt);
	        		date = date.plusYears(1)) {
	            
	            String key = date.format(DateTimeFormatter.ofPattern("yyyy"));
	            
	            if (dbDataMap.containsKey(key)) {
	            	
	                fullList.add(dbDataMap.get(key));
	            } else {
	            	
	                ChartsDTO emptyData = new ChartsDTO();
	                emptyData.setCashDate(key); // "2026" 세팅
	                emptyData.setTagNameCnt(0);
	                fullList.add(emptyData);
	            }
	        }
	    }
	    return fullList;
	}

	/**
	 * 해시태그 재무 통계
	 */
	@Override
	public List<ChartsDTO> getHashtagStatsByFinancial(String startDate, 
			String lastDate, 
			String kind) {
		
		// 날짜 파싱 및 기본값 설정
	    LocalDate startDt = (startDate != null && !startDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 당월의 1일기준으로 스타트
	    					// ex) 2026-01-09 : 2026-01-01
	                        ? LocalDate.parse(startDate) : LocalDate.now().withDayOfMonth(1);
	    LocalDate lastDt = (lastDate != null && !lastDate.isEmpty()) 
	    					// 날짜 값이 있으면 파싱 : 날짜 값이 없으면 다음달 1일로 넘어감
	    					// ex) 2026-01-11 : 2026-02-01 ( startDt + 1 )
	                        ? LocalDate.parse(lastDate) : startDt.plusMonths(1);
		
		ChartsDTO chartsDTO = new ChartsDTO();
		chartsDTO.setStartDate(startDt);
		chartsDTO.setLastDate(lastDt);
		chartsDTO.setKind(kind);
		
		return chartsMapper.financialHashtagStats(chartsDTO);
	}
}
