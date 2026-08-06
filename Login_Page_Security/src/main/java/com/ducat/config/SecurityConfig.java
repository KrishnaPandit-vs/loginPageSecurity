package com.ducat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();		
	}
	@Bean
	public UserDetailsService userDetailsService()
	{
		 UserDetails user=User.builder()
				 .username("Krishna")
				 .password(passwordEncoder().encode("12345"))
				 .roles("ADMIN")
				 .build();
		 return new InMemoryUserDetailsManager(user);
	}
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception
	{
		http
			.csrf(csrf->csrf.disable())
			.authorizeHttpRequests(auth->auth
					.requestMatchers("/login","/error").permitAll()
					.anyRequest().authenticated()
			)
			.formLogin(form->form
					.loginPage("/login")
					.defaultSuccessUrl("/home",true)
					.failureUrl("/error")  
					.permitAll()
			)
			.logout(logout->logout
					.logoutSuccessUrl("/login?logout")
					.permitAll()
					);
		return http.build();
		
	}
}
