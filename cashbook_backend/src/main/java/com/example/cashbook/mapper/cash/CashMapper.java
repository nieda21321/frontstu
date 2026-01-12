package com.example.cashbook.mapper.cash;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.cashbook.dto.cash.CashDTO;


//4) 가계부 캘린더 : 월별 캘린더 UI에 일별 총수입/총지출 표시
//- 특정 날짜 클릭 → 해당 날짜 가계부 상세 목록
@Mapper
public interface CashMapper {
	
	// 일별 수입 / 지출 리스트
	List<CashDTO> dailyCashList(CashDTO cashDTO);
	
	// 일별 수입 / 지출 개별 리스트
	List<CashDTO> dailyCashListByKind(CashDTO cashDTO);
	
	// 일별 가계부 상세 정보 조회 ( id값, cashdate 로 가져오기)
	List<CashDTO> cashInfoDetail(CashDTO cashDTO);
	
	// 가계부 등록 ( 수입, 지출 )
	boolean addCashData(CashDTO cashDTO);
	
	// 가계부 수정 ( 사용자 id, id 값 )
	boolean modifyCashData(CashDTO cashDTO);

	// 가계부 삭제 ( 사용자 id, id 값 )
	boolean deleteCashData(CashDTO cashDTO);
}
