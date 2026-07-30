package com.ems.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ems.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//
//	    UserDetails user = User.builder()
//	            .username("prajwal")
//	            .password("{noop}12345")
//	            .roles("USER")
//	            .build();
//
//	    return new InMemoryUserDetailsManager(user);
//	}
	
//	@Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http)
//            throws Exception {
//
//        http
//        .csrf(csrf -> csrf.disable())
//        .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/api/auth/**").permitAll()
//                .anyRequest().authenticated());
//
//
//        return http.build();
//	}
        
        @Bean
        SecurityFilterChain securityFilterChain(
                HttpSecurity http)
                throws Exception {

            http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/api/auth/**")
//                        .permitAll()
//                        .anyRequest()
//                        .authenticated())
                .authorizeHttpRequests(auth -> auth

                	    .requestMatchers("/api/auth/**")
                	    .permitAll()

                	    .requestMatchers(HttpMethod.GET,
                	            "/api/employees/**")
                	    .hasAnyRole("USER", "ADMIN")

                	    .requestMatchers(HttpMethod.POST,
                	            "/api/employees/**")
                	    .hasRole("ADMIN")

                	    .requestMatchers(HttpMethod.PUT,
                	            "/api/employees/**")
                	    .hasRole("ADMIN")

                	    .requestMatchers(HttpMethod.DELETE,
                	            "/api/employees/**")
                	    .hasRole("ADMIN")

                	    .anyRequest()
                	    .authenticated())
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

            return http.build();
        
    }
        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }
	
	private final JwtAuthenticationFilter jwtFilter;

	public SecurityConfig(
	        JwtAuthenticationFilter jwtFilter) {

	    this.jwtFilter = jwtFilter;
	}
	
}
