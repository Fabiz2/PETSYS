package com.Petsys.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("PetSys - API de Petshop")
                        .version("1.0.0")
                        .description("API para gerencimento de pets, permite cadastrar, " +
                                "listar, filter e ordernar animais"));
    }
}
