package com.example.cashbook.service.user;

import java.util.List;

import com.example.cashbook.dto.user.User;

public interface UserService {
	
	// 사용자 조회
	User findByUsername(String username);
	
	// 회원 가입
	Boolean insertUser(User user); 
		
	// 회원 리스트 조회
	List<User> getUserList(String searchUserCondition);
	
	// 사용자 상세 정보
	User getUserInfoDetail(String username);
	
	// 사용자 정보 수정
	Boolean updateUserInfo(User user);
	
	// 사용자 탈퇴
	Boolean withDrawUser(String username);
}
