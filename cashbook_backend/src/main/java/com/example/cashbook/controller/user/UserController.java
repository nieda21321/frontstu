package com.example.cashbook.controller.user;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cashbook.dto.user.User;
import com.example.cashbook.service.user.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {

	private final UserService userService;
	
	// 회원 리스트 조회
	@GetMapping("/list")
	public ResponseEntity<List<User>> userList(
			@RequestParam String searchUserCondition) {
		
		
		List<User> userlist = userService.getUserList(searchUserCondition);
		
		return ResponseEntity.ok(userlist);
	}
	
	// 사용자 상세 정보
	@GetMapping("/infoDetail/{username}") 
	public ResponseEntity<User> userInfo(
			@PathVariable String username) {
		
		User userDetailInfo = userService.getUserInfoDetail(username);
		
		return ResponseEntity.ok(userDetailInfo);
	}
	
	// 사용자 정보 수정
	@PutMapping("/edit/{username}")
	public ResponseEntity<String> updateUser(
			@RequestBody User updateUser) {
		
		// 서비스에서 실제 업데이트된 행의 개수를 받아옵니다 (int 또는 boolean)
	    Boolean isUpdated = userService.updateUserInfo(updateUser);
	    
	    if (isUpdated) {
	        return ResponseEntity.ok("정보 수정 성공");
	    } else {
	        // 수정된 행이 0개일 때
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("기존 비밀번호가 일치하지 않습니다.");
	    }
	}
	
	// 회원 탈퇴
	@DeleteMapping("/draw/{username}")
	public ResponseEntity<String> drawUser(
			@PathVariable String username) {
		
		userService.withDrawUser(username);
		
		return ResponseEntity.ok("회원 탈퇴 성공");
	}
}
