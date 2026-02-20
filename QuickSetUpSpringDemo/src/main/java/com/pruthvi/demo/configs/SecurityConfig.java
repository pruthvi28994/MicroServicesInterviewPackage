package com.pruthvi.demo.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.pruthvi.demo.securityservice.JwtFilter;
import com.pruthvi.demo.service.UserDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	UserDetailService userDetailService;
	
	JwtFilter jwtAuthenticationFilter;

	public SecurityConfig(UserDetailService userDetailService, JwtFilter jwtAuthenticationFilter) {
		this.userDetailService = userDetailService;
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	// Update the filter chain according to our requirement
	@Bean
	SecurityFilterChain configureFilterChain(HttpSecurity https) {

		return https.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(request -> request.requestMatchers("/**/register-user", "/**/login").permitAll()
						.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)   //We are telling spring not to user UNPAF instead use of own JWTFILTE
				.build();
	}

//	//1. Try with inmemoryAuthentication using custom inputs
//	@Bean
//	UserDetailsService inMemoryUserLoader() {
//		UserDetails users = User.withDefaultPasswordEncoder().username("pruthvi").password("Pruthvi94@").build();
//		return new InMemoryUserDetailsManager(users);
//	}

//	@Bean
//	AuthenticationProvider authenticateProvider() {
//		DaoAuthenticationProvider dao = new DaoAuthenticationProvider(userDetailService);
//		dao.setPasswordEncoder(new BCryptPasswordEncoder());
//		return dao;
//	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
}
