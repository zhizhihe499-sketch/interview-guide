package interview.guide.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Data
@Component
@ConfigurationProperties(prefix = "app.cors")
public class CorsProperties {

    private String allowedOrigins = "http://localhost,http://127.0.0.1,http://localhost:5173";
    private String allowedOriginPatterns = "https://localhost:[*],https://127.0.0.1:[*]";

    public String[] getAllowedOriginsArray() {
        return splitToArray(allowedOrigins);
    }

    public String[] getAllowedOriginPatternsArray() {
        return splitToArray(allowedOriginPatterns);
    }

    private String[] splitToArray(String value) {
        if (value == null || value.isBlank()) {
            return new String[0];
        }

        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(item -> !item.isEmpty())
                .toArray(String[]::new);
    }
}
