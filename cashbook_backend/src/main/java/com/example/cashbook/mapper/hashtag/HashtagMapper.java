package com.example.cashbook.mapper.hashtag;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.cashbook.dto.hashtag.HashtagDTO;


/**
 * 
 * 
7) 해시태그

- cash 테이블 - 1:N - hashtag 테이블

- 하나의 수입/지출 등록에 여러개의 해시태그를 등록 

- 해시태그 목록은  

  ① 전체 사용자가 등록한 카운트의 내림차순으로 출력,

  ② 현재 로그인 사용자가 등록한 카운트의 내림차순으로 출력
 */
@Mapper
public interface HashtagMapper {
	
	// 가계부 상세 정보 조회 ( cashId 값만 가져오기 )
	List<HashtagDTO> hashInfoDetail(Integer id);
	
	// 가계부 등록
	boolean addHashtagData(HashtagDTO hashtagDTO);
	
	// 가계부 수정
	boolean modifyHashtagData(HashtagDTO hashtagDTO);

	// 가계부 삭제 ( id 값 )
	boolean deleteHashtagData(Integer id);
	
	// 해시태그 등록 카운트 리스트 출력
	List<HashtagDTO> hashtagCntList(Integer userId, String mode);
}
