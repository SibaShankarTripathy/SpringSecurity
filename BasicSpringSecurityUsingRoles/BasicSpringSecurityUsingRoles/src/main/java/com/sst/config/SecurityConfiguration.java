package com.sst.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableMethodSecurity
public class SecurityConfiguration {
    
    @Bean
    public UserDetailsService userDetailsService() {
    	UserDetails admin = User.withUsername("Rahul").password("{noop}rahul").roles("ADMIN").build();
    	UserDetails user1 = User.withUsername("Raju").password("{noop}raju").roles("USER").build();
    	UserDetails user2 = User.withUsername("Rajesh").password("{noop}rajesh").roles("PUBLIC").build();
    	return new InMemoryUserDetailsManager(admin,user1,user2);
    }
}

/*
 * Here I used {noop} because by default .password() will except encoded password from UI if it receive plain text then it will not accept login.
 * To resolve this there is two way (For testing purpose ONLY) either use this below method
 
 * 	@Bean
	public PasswordEncoder passwordEncoder() {
    	return NoOpPasswordEncoder.getInstance();
	}
	
	or use {noop}.
 * So as a result by using above thing we are informing to spring security like compare password as plain text.
 * 
 */
