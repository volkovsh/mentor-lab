package com.mentorlab.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mentorLabOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Mentor Lab API")
                        .description(
                                "Бронирование менторских слотов. JWT выдаётся вручную (jjwt), проверка через "
                                        + "Spring OAuth2 Resource Server. Кэш Caffeine, Resilience4j, Kafka, RabbitMQ.")
                        .version("1.0"));
    }
}
