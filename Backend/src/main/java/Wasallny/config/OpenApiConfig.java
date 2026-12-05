package Wasallny.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI wassalnyOpenApi(@Value("${app.api.server-url:http://localhost:8081}") String serverUrl) {
        return new OpenAPI()
                .info(new Info()
                        .title("Wassalny API - وصلني")
                        .version("v1")
                        .description("Public transport routes, rides and journey planning for Egypt. "
                                + "Shared by the Angular web app and the iOS / Android apps.")
                        .contact(new Contact().name("Wassalny Team"))
                        .license(new License()))
                .servers(List.of(new Server().url(serverUrl)));
    }

    @Bean
    public GroupedOpenApi v1Api() {
        return GroupedOpenApi.builder().group("v1").pathsToMatch("/api/v1/**").build();
    }
}
