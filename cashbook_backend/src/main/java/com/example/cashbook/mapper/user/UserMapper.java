package com.example.cashbook.mapper.user;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import com.example.cashbook.dto.user.User;

@Mapper
public interface UserMapper {

	// 사용자 조회
    User findByUsername(String username);

    // 회원가입
    @Options(useGeneratedKeys = true, keyProperty = "id")
    Boolean insertUser(User user);
    
    // 회원 리스트 조회
    List<User> searchUserList(String searchUserCondition);
    
    // 사용자 상세 정보
    User userInfoDetail(String username);
    
    // 사용자 정보 수정
    Boolean modifyUserInfo(User updateUser);
    
    // 사용자 탈퇴
    Boolean drawUser(String username);
}