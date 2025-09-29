package com.tdc.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tdc.config.JwtUtil;
import com.tdc.dao.AppUserDao;
import com.tdc.dto.AuthRequest;
import com.tdc.dto.AuthResponse;
import com.tdc.entity.AppUser;
import com.tdc.repo.AppUserRepo;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{

	@Autowired
	private AppUserDao userDao;
	
	 private final AuthenticationManager authenticationManager;
	 private final JwtUtil jwtUtil;
	 private final AppUserRepo userRepository;
	 private final PasswordEncoder passwordEncoder;

	 public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, AppUserRepo userRepository, PasswordEncoder passwordEncoder) 
	 {
		 this.authenticationManager = authenticationManager;
	     this.jwtUtil = jwtUtil;
	     this.userRepository = userRepository;
	     this.passwordEncoder = passwordEncoder;
	 }
	
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody AuthRequest request) 
	{
		Optional<AppUser> existing = userRepository.findByUsername(request.getUserName());
	    if (existing.isPresent()) 
	    {
	    	return ResponseEntity.badRequest().body("Username already exists");
	    }
	    AppUser u = new AppUser();
	    u.setUserName(request.getUserName());
	    u.setUserPassword(passwordEncoder.encode(request.getUserPassword()));
	    u.setUserRole("ROLE_USER");
	    userDao.saveAppUser(u);
	    return ResponseEntity.ok("User registered");
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request) 
	{
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserName(), request.getUserPassword()));
	    String token = jwtUtil.generateToken(request.getUserName());
	    return ResponseEntity.ok(new AuthResponse(token));
	}
}
