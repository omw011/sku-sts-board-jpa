package com.omwwmo.boardjpa.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.omwwmo.boardjpa.service.BoardUserDetailsService;

@Configuration
public class WebSecurityConfig {
	private static final String[] PERMIT_ALL_PATTERNS = {
			"/board/login",
			"/board/signup",
			"/board/user",
			"/board/list"
	};
	
	@Bean
	WebSecurityCustomizer configure() {
		return (web) -> web.ignoring().requestMatchers("/static/**");
	}
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(PERMIT_ALL_PATTERNS).permitAll()
						.anyRequest().authenticated())
				.formLogin(frm -> frm
						.loginPage("/board/login")
						.defaultSuccessUrl("/board/list"))
				.logout(logout -> logout
						.invalidateHttpSession(true))
//					.csrf(AbstractHttpConfigurer::disable)	//csrf 미적용 방법
				.build();
	}
	
	@Bean
	AuthenticationManager authenticationManager (HttpSecurity http, BCryptPasswordEncoder bCryptPasswordEncoder,
			BoardUserDetailsService boardUserDetailsService) throws Exception {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(boardUserDetailsService);
		authProvider.setPasswordEncoder(bCryptPasswordEncoder);
		
		return new ProviderManager(authProvider);
	}
	
	@Bean
	BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
