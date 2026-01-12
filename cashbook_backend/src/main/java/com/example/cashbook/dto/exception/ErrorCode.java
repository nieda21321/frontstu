package com.example.cashbook.dto.exception;

import org.springframework.http.HttpStatus;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ErrorCode {
	
    public static final ErrorDefinition INVALID_USER =
            new ErrorDefinition("INVALID_USER", HttpStatus.BAD_REQUEST, "사용자 정보 오류");

    public static final ErrorDefinition INVALID_SEARCH_CONDITION =
            new ErrorDefinition("INVALID_SEARCH_CONDITION", HttpStatus.BAD_REQUEST, "검색 조건 오류");
    
    public static final ErrorDefinition INVALID_INPUT =
            new ErrorDefinition("INVALID_INPUT", HttpStatus.BAD_REQUEST, "입력 정보 오류");

    public static final ErrorDefinition INTERNAL_SERVER_ERROR =
            new ErrorDefinition("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류");
    
    public static final ErrorDefinition DATA_NOT_FOUND =
            new ErrorDefinition("DATA_NOT_FOUND", HttpStatus.INTERNAL_SERVER_ERROR, "데이터 오류");
}
