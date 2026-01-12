package com.example.cashbook.dto.user;

import lombok.Data;

@Data
public class User { // 도메인 entity
    private Long id;
    private String username;
    private String password;
    private String role;
    private String createAt;
    
    // 검색조건용
    private String searchUserCondition;
    
    // 사용자 정보 수정 시
    private String oldPassword;
    private String newPassword;
}
