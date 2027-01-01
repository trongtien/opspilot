package com.opspilot.core;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "OpsPilot API",
        version = "v1",
        description = """
            OpsPilot is an Agentic AI platform
            for intelligent task automation and orchestration.
            """,
        contact = @Contact(
            name = "OpsPilot Engineering Team"
        )
    )
)
public class DocsConfiguration {
}
