package tz.co.saikolojia.saikolojiakiganjani.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        servers = {@Server(url = "http://154.118.227.229:8888")},
        info = @Info(
                title = "SAIKOLOJIA KIGANJANI API DOCUMENT",
                version = "v1",
                description = "Saikolojia kiganjani Rest API Server for bulk sms integration",
                license = @License(
                        name = "MIT License"
                ),
                contact = @Contact(
                        name = "Banza Timothy (@getArrays)"
                )
        )
)
public class SwaggerUiConfig {
}
