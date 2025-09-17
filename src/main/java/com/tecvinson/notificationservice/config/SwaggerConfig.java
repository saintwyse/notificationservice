//package com.tecvinson.notificationservice.config;
//
//import io.swagger.v3.oas.models.ExternalDocumentation;
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.info.Contact;
//import io.swagger.v3.oas.models.info.Info;
//import io.swagger.v3.oas.models.info.License;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class SwaggerConfig {
//
//    @Bean
//    public OpenAPI notificationServiceOpenAPI() {
//        return new OpenAPI()
//                .info(new Info()
//                        .title("Notification Service API")
//                        .version("1.0.0")
//                        .description("API documentation for sending notification vai Email, SMS using RabbitMQ")
//                        .contact(new Contact()
//                                .name("Chijioke")
//                                .email("amahchijioke1@gmail.com")
//                                .url("http://gitHub.com/saintwyse") // update with your repo
//                        )
//                        .license(new License()
//                                .name("Apache 2.0")
//                                .url("http://springdoc.org")
//                        )
//                )
//                .externalDocs(new ExternalDocumentation()
//                        .description("Project GitHub Repo")
//                        .url("https://github.com/saintwyse")); // update with your repo
//    }
//}
//
