package org.idat.Parcial.SwaggerConfig;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Swagger {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("API de Solicitudes - Examen Parcial IDAT")
                .version("1.0.0")
                .description("API REST para gestionar solicitudes de soporte técnico. Incluye validaciones, manejo de errores y persistencia simulada."));
    }
}