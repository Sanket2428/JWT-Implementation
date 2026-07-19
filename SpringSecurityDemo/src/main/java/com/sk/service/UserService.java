package com.sk.service;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;

import com.sk.entity.LoginResponse;
import com.sk.entity.User;

public interface UserService {
	User createUser(User user);

	LoginResponse loginWithUserName(String userName);
}
