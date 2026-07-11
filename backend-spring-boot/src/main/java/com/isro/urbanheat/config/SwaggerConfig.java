package com.isro.urbanheat.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuation
public OpenAPI urbanheatOpenAPI() {
    final String securitySchemeName = "bearerAuth";

    return new OpenAPI()
            .info(new Info()
                    .title("Urban Heat Intelligence API")
                    .description("Backend API for the AI-Powered Urban Heat Intelligence & Cooling Recommendation System")
                    .version("v1.0"))
            .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
            .components(new Components()
                    .addSecuritySchemes(securitySchemeName,
                            new SecurityScheme()
                                    .name(securitySchemeName)
                                    .type(SecurityScheme.Type.HTTP)
                                    .scheme("bearer")
                                    .bearerFormat("JWT")

                    )
            );

}