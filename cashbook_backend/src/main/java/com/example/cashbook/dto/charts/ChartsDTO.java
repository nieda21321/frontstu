package com.example.cashbook.dto.charts;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class ChartsDTO {
	
	// 서버에서 프론트로 던질때 날짜는 문자열값으로 던질거임
	// 어차피 통계에서 글자로 출력해야함
	private String userCreateDate;
	private Integer userCreateDateCnt;
	
	// 서버 -> 프론트로 던질때는 JsonFormat 으로 처리
	// 프론트단 -> 서버로 날짜값 들어올때는 DateTimeFormat으로 처리
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate startDate;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate lastDate;
	
	// 월 금액 통계 ( 수입, 지출, 순수익 )
	// 서버에서 프론트로 던질때 날짜는 문자열값으로 던질거임
	// 어차피 통계에서 글자로 출력해야함
	private String cashDate;
	private Integer incomeMoneySum;
	private Integer outgoMoneySum;
	private Integer netProfitMoneySum;
	
	// 해시태그 통계
	private String tagName;
	private Integer tagNameCnt;
	
	// 조건 조회 파라미터 값
	private Integer userId;
	private String mode;
	private String kind;
}
