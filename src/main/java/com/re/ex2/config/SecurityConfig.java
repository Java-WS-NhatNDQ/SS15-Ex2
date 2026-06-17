package com.re.ex2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/auth/register", "/api/auth/login").permitAll()
                        .requestMatchers("/api/**").authenticated()
                        .anyRequest().authenticated()
                )

                // Vô hiệu hóa CSRF vì ứng dụng di động sử dụng Stateless Token, không dùng Cookie
                .csrf(csrf -> csrf.disable())

                // Vô hiệu hóa Form Login mặc định (không chuyển hướng về trang login giao diện)
                .formLogin(form -> form.disable())

                // Vô hiệu hóa HTTP Basic Login nếu không sử dụng
                .httpBasic(basic -> basic.disable())

                // Đảm bảo Spring Security không tạo hoặc sử dụng Session trên Server (Stateless)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }
}
