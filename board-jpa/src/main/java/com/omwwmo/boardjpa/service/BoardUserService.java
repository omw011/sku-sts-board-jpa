package com.omwwmo.boardjpa.service;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.omwwmo.boardjpa.domain.BoardUser;
import com.omwwmo.boardjpa.dto.AddUserRequest;
import com.omwwmo.boardjpa.repository.BoardUserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BoardUserService {
	private final BoardUserRepository boardUserRepository;
	private final BCryptPasswordEncoder bCryptPasswordEncoder;
	
	public Long save(AddUserRequest dto) {
		return boardUserRepository.save(BoardUser.builder()
										.username(dto.getUsername())
										.password(bCryptPasswordEncoder.encode(dto.getPassword()))
										.build()).getId();
	}
	
	public BoardUser getUser(String username) {
		Optional<BoardUser> _boardUser = this.boardUserRepository.findByUsername(username);
		if(_boardUser.isPresent()) {
			return _boardUser.get();
		}else {
			throw new DataNotFoundException("boarduser not found!");
		}
	}
}
