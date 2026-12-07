package com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * Request body for creating a charging session.
 *
 * @author RSSint
 */
public record CreateChargingSessionResource(
        @NotNull @Positive Long stationId,
        @NotBlank @Pattern(regexp = "[A-Z]{3}[0-9]{3}") String vehiclePlate,
        @NotNull @DecimalMin("0.01") @Digits(integer = 13, fraction = 2) BigDecimal requestedEnergyAmount,
        @NotBlank @Pattern(regexp = "KWH|WH") String requestedEnergyUnit,
        @NotBlank @Pattern(regexp = "[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}") String requestedAt) {
}
