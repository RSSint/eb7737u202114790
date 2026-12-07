package com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Academic vehicle plate format used by the charging API.
 *
 * @author RSSint
 */
public record VehiclePlate(String value) {
    private static final Pattern FORMAT = Pattern.compile("[A-Z]{3}[0-9]{3}");

    public VehiclePlate {
        Objects.requireNonNull(value, "vehicle plate is required");
        if (!FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("vehicle plate must contain three uppercase letters and three digits");
        }
    }
}
