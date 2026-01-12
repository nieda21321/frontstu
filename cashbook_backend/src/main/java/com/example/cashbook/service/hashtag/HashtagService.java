package com.example.cashbook.service.hashtag;

import java.util.List;

import com.example.cashbook.dto.hashtag.HashtagDTO;

public interface HashtagService {

	// 해시태그 등록 카운트 순위 출력
	List<HashtagDTO> getHashtagCntRankList(Integer userId, String mode);
}
