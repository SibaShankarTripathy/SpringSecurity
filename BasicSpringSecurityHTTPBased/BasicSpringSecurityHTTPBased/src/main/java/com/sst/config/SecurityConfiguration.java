package com.sst.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
//@EnableWebSecurity 
/* 
 * This @EnableWebSecurity annotation is not required because already SpringBoot maintain AutoConfiguration.
 * Generally in non SpringBoot application we need this.
 */
public class SecurityConfiguration {

	/*
	 * This is a configuration class and I use here defaultSecurityFilterChain() to see how internally default security works.
	 * This defaultSecurityFilterChain() is a predefined method.
	 * This method contains both formLogin and httpBasic.
	 * Comment or Uncomment one of them and test through postman or browser.
	 * 
	 * When you comment formLogin then you will unable to see the Login and Logout screen. 
	 * When you hit the URL after run program you will get default pop up window to enter login details. So every time you should need to restart the program for logout.
	 * Also you will not see the Payload tab in browser which contain username and password in text format.
	 * 
	 * When you comment httpBasic then you will able to login from browser but you cannot use as API call from postman.
	 * 
	 * To see default login/logout screen in browser formLogin is responsible.
	 * To see API call from postman httpBasic is responsible.
	 * 
	 * Here I am validating the default Security Filter Chain but if you want your custom logic in filter chain then use securityFilterChain() method
	 * 
	 * Normally in this configuration browser maintain one cookie/session which is display in browser tab so to make it state less request I add one line in below config code.
	 * 
	 */
	
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
	    http
	        .authorizeHttpRequests(auth -> auth
	            .anyRequest().authenticated()
	        )
	        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // I added this line to remove cookie
	        //.formLogin(Customizer.withDefaults())
	        .httpBasic(Customizer.withDefaults());

	    return http.build();
	}
}
