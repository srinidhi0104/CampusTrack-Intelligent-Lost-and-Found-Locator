//package com.example.InfosysSpringBoardProject.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http.csrf().disable() // disable CSRF for testing APIs
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/api/**").permitAll() // allow all API calls
//                .anyRequest().authenticated()
//            )
//            .httpBasic().disable(); // disable default basic auth
//
//        return http.build();
//    }
//}

//
//package com.example.InfosysSpringBoardProject.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//            .csrf().disable() // Disable CSRF for simplicity
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/", "/signup.html", "/login.html", "/home.html", "/api/**", "/**").permitAll()
//                .anyRequest().permitAll()
//            )
//            .headers(headers -> headers.frameOptions().disable()) // for static resources
//            .formLogin().disable()
//            .httpBasic().disable();
//
//        return http.build();
//    }
//}
//


package com.example.InfosysSpringBoardProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // Disable CSRF for API testing and static pages
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/signup.html", "/login.html", "/home.html", "/api/**", "/**").permitAll()
                .anyRequest().permitAll()
            )
            .headers(headers -> headers.frameOptions().disable()) // Allow static resources
            .formLogin().disable()
            .httpBasic().disable();

        return http.build();
    }
}


