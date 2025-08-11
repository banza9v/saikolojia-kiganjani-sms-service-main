package tz.co.saikolojia.saikolojiakiganjani.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "tz.co.saikolojia-kiganjani")
public class ApplicationPropertiesConfig {

    private String api_key;
    private String secret_key;
    private String source_address;
    private String downstream_url;

}
