package com.tdc.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import com.tdc.dao.AppUserDao;
import com.tdc.entity.AppUser;
import com.tdc.repo.AppUserRepo;

import java.io.IOException;
import java.util.Arrays;
import java.util.stream.Collectors;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter 
{
	private final JwtUtil jwtUtil;
	private final AppUserRepo userRepository;
	@Autowired
	private AppUserDao userDao;
	
	public JwtAuthenticationFilter(JwtUtil jwtUtil, AppUserRepo userRepository) 
	{
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException 
	{
		String token = getJwtFromRequest(request);
		
//		System.out.println("Authorization header = " + request.getHeader("Authorization"));
//		System.out.println("Extracted token = " + token);
//		System.out.println("Valid token? " + jwtUtil.validateToken(token));
	    
	    if(StringUtils.hasText(token) && jwtUtil.validateToken(token)) 
	    {
	    	String username = jwtUtil.getUsernameFromToken(token);
	        com.tdc.entity.AppUser appUser = userRepository.findByUsername(username).orElse(null);
	        if (appUser != null) 
	        {
	        	UserDetails userDetails = new org.springframework.security.core.userdetails.User( appUser.getUserName(), appUser.getUserPassword(),
	        			Arrays.stream(appUser.getUserRole().split(",")).map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
	        	UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
	            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	            SecurityContextHolder.getContext().setAuthentication(authentication);
	        }
	    }
	        filterChain.doFilter(request, response);
	}

	private String getJwtFromRequest(HttpServletRequest request) 
	{
		String header = request.getHeader("Authorization");
	    if (StringUtils.hasText(header) && header.startsWith("Bearer ")) 
	    {
	    	return header.substring(7);
	    }
	    return null;
	}
}
