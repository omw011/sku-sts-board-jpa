package com.omwwmo.boardjpa.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.omwwmo.boardjpa.dto.AddUserRequest;
import com.omwwmo.boardjpa.service.BoardUserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/board")
public class UserApiController {
	private final BoardUserService boardUserService;
	
	@PostMapping("/user")
	public String signup(AddUserRequest request) {
		boardUserService.save(request);
		return "redirect:/board/login";
	}
	
	@GetMapping("/logout")
	public String logout(HttpServletRequest request, HttpServletResponse response) {
		new SecurityContextLogoutHandler().logout(request, response, SecurityContextHolder.getContext().getAuthentication());
		
		return "redirect:/board/list";
	}
}
