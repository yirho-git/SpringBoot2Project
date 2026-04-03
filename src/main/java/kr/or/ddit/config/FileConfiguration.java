package kr.or.ddit.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


// @Configuration 어노테이션은 여러 Config 설정을 담당할 클래스입니다.
// 즉, Bean을 등록할 때 사용합니다.
// WebMvcConfigurer 객체는 Spring MVC의 java 기반 설정을 사용자 정의하고 확장하기 위해 제공되는 인터페이스로,
// SpringBoot는 기본적으로 Spring MVC의 자동 구성이 활성화 되기 때문에 필요한 기능을 추가하거나 변경할 때 해당
// 객체의 메서드를 재정의하여 설정을 클래스로 활용할 수 있습니다

@Configuration
public class FileConfiguration implements WebMvcConfigurer{

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		// 정적 리소스의 경로를 설정할 수 있습니다.
		// 클라이언트로부터 요청 받은 request에 담긴 파일을 업로드시, 파일을 저장할 공간을 'C:/upload'로 지정하고
		// 해당 local경로에 접근할 수 있는 URI를 '/upload/'로 설정합니다.
 		registry.addResourceHandler("/upload/**")	// 시스템에서 루트를 바라보고 있는 upload로 시작하는 것들을 핸들링
				.addResourceLocations("file:///C:/upload/");
		WebMvcConfigurer.super.addResourceHandlers(registry);
	}

}
