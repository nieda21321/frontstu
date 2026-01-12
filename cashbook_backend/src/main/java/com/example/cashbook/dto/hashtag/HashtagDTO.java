package com.example.cashbook.dto.hashtag;

import lombok.Data;

@Data
public class HashtagDTO {

	// cash 테이블 id PK
	private Integer id;
	// 해시태그명
	private String tagName;
	
	//등록 카운트 리스트 관련 변수
	private Integer cnt;
	private String mode;
}
