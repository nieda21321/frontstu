package com.example.cashbook.service.hashtag.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cashbook.dto.exception.CustomException;
import com.example.cashbook.dto.exception.ErrorCode;
import com.example.cashbook.dto.hashtag.HashtagDTO;
import com.example.cashbook.mapper.hashtag.HashtagMapper;
import com.example.cashbook.service.hashtag.HashtagService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class HashtagServiceImpl implements HashtagService{
	
	private final HashtagMapper hashtagMapper;

	@Override
	public List<HashtagDTO> getHashtagCntRankList(Integer userId, String mode) {

		if (userId != null && userId != 0) {
			
			return hashtagMapper.hashtagCntList(userId, mode);
		}
		
		throw new CustomException(ErrorCode.INVALID_USER);
	}
}
