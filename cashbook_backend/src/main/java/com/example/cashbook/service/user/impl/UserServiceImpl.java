package com.example.cashbook.service.user.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cashbook.dto.exception.CustomException;
import com.example.cashbook.dto.exception.ErrorCode;
import com.example.cashbook.dto.user.User;
import com.example.cashbook.mapper.user.UserMapper;
import com.example.cashbook.service.user.UserService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	private final UserMapper userMapper;

	// 사용자 조회
	@Override
	public User findByUsername(String username) {
		
		return userMapper.findByUsername(username);
	}

	// 회원 가입
	@Override
	public Boolean insertUser(User user) {

		return userMapper.insertUser(user);
	}

	// 회원 리스트 조회
	@Override
	public List<User> getUserList(String searchUserCondition) {

		return userMapper.searchUserList(searchUserCondition);
	}

	// 사용자 상세 정보
	@Override
	public User getUserInfoDetail(String username) {
		
		if ( username != null && !username.isEmpty()) {
			
			return userMapper.userInfoDetail(username);
		}
		
		throw new CustomException(ErrorCode.INVALID_USER);
	}

	// 사용자 정보 수정
	@Override
	public Boolean updateUserInfo(User updateUser) {
		
		String username = updateUser.getUsername();
		
		if ( username != null && !username.isEmpty()) {
			
			return userMapper.modifyUserInfo(updateUser);
		}
		
		throw new CustomException(ErrorCode.INVALID_USER);
	}

	// 회원 탈퇴
	@Override
	public Boolean withDrawUser(String username) {
		
		if ( username != null && !username.isEmpty()) {
			
			return userMapper.drawUser(username);
		}
		
		throw new CustomException(ErrorCode.INVALID_USER);
	}
}
