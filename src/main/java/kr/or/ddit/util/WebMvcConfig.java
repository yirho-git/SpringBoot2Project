package kr.or.ddit.util;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 웹에서 /images/** 로 요청하면, 로컬의 /home/user/images/ 에서 파일을 찾음
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:///D:/upload/"); 
                // 윈도우의 경우: file:///C:/uploads/
    }
}
