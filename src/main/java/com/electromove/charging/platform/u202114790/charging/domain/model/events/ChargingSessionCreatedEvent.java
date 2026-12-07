package com.electromove.charging.platform.u202114790.charging.domain.model.events;

import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Published after a pending session receives its generated identifier.
 *
 * @author RSSint
 */
public record ChargingSessionCreatedEvent(Long stationId, Long sessionId,
                                           Energy requestedEnergy, LocalDateTime requestedAt) {
    public ChargingSessionCreatedEvent {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("station id must be positive");
        }
        if (sessionId == null || sessionId <= 0) {
            throw new IllegalArgumentException("session id must be positive");
        }
        Objects.requireNonNull(requestedEnergy, "requested energy is required");
        Objects.requireNonNull(requestedAt, "requested time is required");
    }
}
