package com.electromove.charging.platform.u202114790.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

/**
 * Aggregate representing a request to reserve energy at a charging station.
 *
 * @author RSSint
 */
public final class ChargingSession {
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long stationId;
    private final VehiclePlate vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;

    private ChargingSession(Long id, Long stationId, VehiclePlate vehiclePlate, Energy requestedEnergy,
                            SessionStatus sessionStatus, LocalDateTime requestedAt) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("session id must be positive");
        }
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("station id must be positive");
        }
        this.id = id;
        this.stationId = stationId;
        this.vehiclePlate = Objects.requireNonNull(vehiclePlate, "vehicle plate is required");
        this.requestedEnergy = Objects.requireNonNull(requestedEnergy, "requested energy is required");
        if (requestedEnergy.amount().signum() <= 0) {
            throw new IllegalArgumentException("requested energy must be greater than zero");
        }
        this.sessionStatus = Objects.requireNonNull(sessionStatus, "session status is required");
        this.requestedAt = Objects.requireNonNull(requestedAt, "requested time is required");
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("requested time must not be in the future in America/Lima");
        }
    }

    public static ChargingSession pending(Long stationId, VehiclePlate vehiclePlate,
                                          Energy requestedEnergy, LocalDateTime requestedAt) {
        return new ChargingSession(null, stationId, vehiclePlate, requestedEnergy,
                SessionStatus.PENDING, requestedAt);
    }

    public static ChargingSession rehydrate(Long id, Long stationId, VehiclePlate vehiclePlate,
                                             Energy requestedEnergy, SessionStatus sessionStatus,
                                             LocalDateTime requestedAt) {
        return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
    }

    public ChargingSession withId(Long generatedId) {
        return new ChargingSession(generatedId, stationId, vehiclePlate, requestedEnergy,
                sessionStatus, requestedAt);
    }

    public Long id() {
        return id;
    }

    public Long stationId() {
        return stationId;
    }

    public VehiclePlate vehiclePlate() {
        return vehiclePlate;
    }

    public Energy requestedEnergy() {
        return requestedEnergy;
    }

    public SessionStatus sessionStatus() {
        return sessionStatus;
    }

    public LocalDateTime requestedAt() {
        return requestedAt;
    }
}
