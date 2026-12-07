package com.electromove.charging.platform.u202114790.shared.interfaces.rest;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/**
 * Public API metadata for the ElectroMove charging platform.
 *
 * @author RSSint
 */
@Configuration
@OpenAPIDefinition(info = @Info(title = "ElectroMove Charging API",
        version = "v1", description = "API for energy reservations at charging stations"))
public class OpenApiConfiguration {
}
