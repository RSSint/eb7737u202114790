package com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Unique public code assigned to a charging station.
 *
 * @author RSSint
 */
public record StationCode(String value) {
    private static final Pattern FORMAT = Pattern.compile("EM-[0-9]{6}");

    public StationCode {
        Objects.requireNonNull(value, "station code is required");
        if (!FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("station code must match EM-XXXXXX");
        }
    }
}
