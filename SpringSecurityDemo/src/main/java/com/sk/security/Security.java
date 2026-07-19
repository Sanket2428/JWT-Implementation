package com.sk.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.sk.service.CustomUserDetailsService;
import com.sk.service.JWTFilter;

@Configuration
@EnableWebSecurity
public class Security {
	
	@Autowired
	JWTFilter filter;
	
	@Bean
	public BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Autowired
	CustomUserDetailsService service;
	
	@Bean
	public DaoAuthenticationProvider authenticationManager() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(service);
		provider.setPasswordEncoder(encoder());
		return provider;
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration auth)
	{
		return auth.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain manageSecurity(HttpSecurity http) throws Exception {

	    http.csrf(csrf -> csrf.disable());

	    http.authorizeHttpRequests(auth -> auth
	            .requestMatchers("/welcome", "/create","/authenticate").permitAll()
	            .requestMatchers("/admin").hasRole("ADMIN")
	            .requestMatchers("/user").hasRole("USER")
	            .anyRequest().authenticated()
	    );

	    http.addFilterBefore(filter,
	            UsernamePasswordAuthenticationFilter.class);

	    http.httpBasic(Customizer.withDefaults());

	    http.formLogin(form -> form.permitAll());

	    return http.build();
	}
}
