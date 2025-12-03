package com.du.boardservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final JwtAuthenticationInterceptor jwtAuthenticationInterceptor;

    public WebConfig(JwtAuthenticationInterceptor jwtAuthenticationInterceptor) {
        this.jwtAuthenticationInterceptor = jwtAuthenticationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtAuthenticationInterceptor)
                // JWT 검증이 필요한 경로
                .addPathPatterns("/api/boards/**", "/api/comments/**")
                // JWT 검증 제외 경로 (조회는 누구나 가능)
                .excludePathPatterns(
                        "/api/boards",                 // 게시글 목록 조회
                        "/api/boards/*",               // 게시글 상세 조회 (숫자 ID만)
                        "/api/boards/author/*",        // 작성자별 조회
                        "/api/comments/board/*",       // 특정 게시글의 댓글 조회
                        "/api/comments/author/*"       // 작성자별 댓글 조회
                );
    }
}
