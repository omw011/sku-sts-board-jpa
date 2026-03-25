package com.omwwmo.boardjpa.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.omwwmo.boardjpa.repository.BoardUserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BoardUserDetailsService implements UserDetailsService {
	private final BoardUserRepository boardUserRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return boardUserRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
	}
	
	
}
