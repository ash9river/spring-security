package com.example.demo.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    // 비밀번호 암호화 전략
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                // 평문 그대로 반환
                return rawPassword.toString();
            }

            @Override
            public boolean matches(CharSequence rawPassword, String storedPassword) {
                // 그대로 비교
                return storedPassword.equals(rawPassword.toString());
            }
        };
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // SecurityFilterChain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 4-1) CSRF 비활성화 (REST API 등에서 필요할 때)
                .csrf(AbstractHttpConfigurer::disable)

                // (2) H2 콘솔 프레임 허용 → sameOrigin 또는 disable
                .headers(headers -> headers
                                // 프레임을 같은 출처에서만 허용
                                .frameOptions(FrameOptionsConfig::sameOrigin)
                        // 또는 완전 비활성화: .frameOptions(frame -> frame.disable())
                )
                // 4-2) URL별 인가(Authorization) 설정
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**", "/login", "/css/**","/h2-console/**").permitAll()     // 공개 경로
                        .requestMatchers("/admin/**").hasRole("ADMIN") // ADMIN 권한만
                        .anyRequest().authenticated()                  // 나머지 요청은 모두 인증 필요
                )

                // 4-3) 폼 로그인(Form Login) 설정
                .formLogin(Customizer.withDefaults())
                // 4-4) 로그아웃(Logout) 설정
                .logout(LogoutConfigurer::permitAll)

                // 4-5) (선택) HTTP Basic 인증 활성화
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
