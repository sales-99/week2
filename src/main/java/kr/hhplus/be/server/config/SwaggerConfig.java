package kr.hhplus.be.server.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI openAPI(){
        return new OpenAPI()
        .components(new Components())
        .info(apiInfo());
    }

    private Info apiInfo(){
        return new Info()
        .title("항해 99 - 2주차 백엔드 서버 API 문서")
        .description("항해 99 백엔드 라이트 2주차 API 문서입니다.")
        .version("v1.0.0");
    }
}