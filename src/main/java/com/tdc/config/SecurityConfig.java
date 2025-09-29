package com.tdc.config;

import org.springframework.stereotype.Component;

import com.tdc.repo.AppUserRepo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.*;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig 
{
	 private final JwtUtil jwtUtil;
	 private final AppUserRepo userRepository;
	 
	 @Autowired
	 public SecurityConfig(JwtUtil jwtUtil, AppUserRepo userRepository) 
	 {
		 this.jwtUtil = jwtUtil;
	     this.userRepository = userRepository;
	 }


//	@Bean
//	public UserDetailsService userDetailsService() 
//	{
//		return username -> userRepository.findByUsername(username).map(u -> User.withUsername(u.getUserName()).password(u.getUserPassword())
//				.authorities(u.getUserRole().split(",")).build()).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
//	}
	 
	 @Bean
	 public UserDetailsService userDetailsService() {
	     return username -> userRepository.findByUsername(username)
	             .map(u -> User.withUsername(u.getUserName())
	                     .password(u.getUserPassword())
	                     .authorities(u.getUserRole().split(","))
	                     .build())
	             .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
	 }

	@Bean
	public PasswordEncoder passwordEncoder() 
	{
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManager(UserDetailsService uds) 
	{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	    provider.setUserDetailsService(uds);
	    provider.setPasswordEncoder(passwordEncoder());
	    return new ProviderManager(provider);
	    
	}
	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter() 
	{
		return new JwtAuthenticationFilter(jwtUtil, userRepository);
		
	}
	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	    http.csrf(csrf -> csrf.disable())
//	        .exceptionHandling(ex -> ex.authenticationEntryPoint(new JwtAuthenticationEntryPoint()))
//	        .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//	        .authorizeHttpRequests(auth -> auth
//	            .requestMatchers("/api/auth/login", "/api/auth/register").permitAll()
//	            .anyRequest().authenticated()
//	        );
//
//	    http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
//	    return http.build();
//	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception 
	{
		http.csrf(csrf -> csrf.disable()).exceptionHandling(ex -> ex.authenticationEntryPoint(new JwtAuthenticationEntryPoint()))
		.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(auth -> auth
				.requestMatchers("/api/auth/**").permitAll().anyRequest().authenticated());
		http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
	
	
}
