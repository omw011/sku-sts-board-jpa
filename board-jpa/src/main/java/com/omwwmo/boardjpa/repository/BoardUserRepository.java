package com.omwwmo.boardjpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omwwmo.boardjpa.domain.BoardUser;

public interface BoardUserRepository extends JpaRepository<BoardUser, Long> {
	Optional<BoardUser> findByUsername(String username);
}
