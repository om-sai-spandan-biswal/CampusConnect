package com.CampusConnect.backend.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(
                        AbstractHttpConfigurer
                                ::disable) // Allows POST/PUT/DELETE requests without CSRF tokens //FIXME : it all done
                // correctly when i implemented security
                .authorizeHttpRequests(
                        auth -> auth.anyRequest().permitAll() // Opens all endpoints without login
                        );

        return http.build();
    }
}
