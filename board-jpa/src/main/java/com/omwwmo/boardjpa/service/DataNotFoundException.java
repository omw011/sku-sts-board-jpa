package com.omwwmo.boardjpa.service;

public class DataNotFoundException extends RuntimeException {
	DataNotFoundException() {}
	DataNotFoundException(String message) {
		super(message);
	}
}
