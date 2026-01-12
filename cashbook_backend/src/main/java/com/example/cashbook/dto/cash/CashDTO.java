package com.example.cashbook.dto.cash;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class CashDTO {

	
	private Integer id;
	// 사용자
	private Integer userId;
	// 수입(income), 지출(outgo)
	private String kind;
	// 지출내용
	private String memo;
	// 금액
	private Integer money;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate cashDate;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate startDate;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate lastDate;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate selectDate;
	private Integer income;
	private Integer outgo;
	private Integer totalMoney;
}