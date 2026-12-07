package com.electromove.charging.platform.u202114790.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.StationCode;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;

import java.util.Objects;

/**
 * Station aggregate responsible for its energy balance and single connector.
 *
 * @author RSSint
 */
public final class ChargingStation {
    private final Long id;
    private final StationCode stationCode;
    private final String locationCode;
    private final Energy availableEnergy;
    private final Long activeSessionId;

    private ChargingStation(Long id, StationCode stationCode, String locationCode,
                            Energy availableEnergy, Long activeSessionId) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("station id must be positive");
        }
        this.id = id;
        this.stationCode = Objects.requireNonNull(stationCode, "station code is required");
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("location code is required");
        }
        this.locationCode = locationCode;
        this.availableEnergy = Objects.requireNonNull(availableEnergy, "available energy is required");
        if (activeSessionId != null && activeSessionId <= 0) {
            throw new IllegalArgumentException("active session id must be positive");
        }
        this.activeSessionId = activeSessionId;
    }

    public static ChargingStation create(StationCode stationCode, String locationCode, Energy availableEnergy) {
        return new ChargingStation(null, stationCode, locationCode, availableEnergy, null);
    }

    public static ChargingStation rehydrate(Long id, StationCode stationCode, String locationCode,
                                             Energy availableEnergy, Long activeSessionId) {
        return new ChargingStation(id, stationCode, locationCode, availableEnergy, activeSessionId);
    }

    public ChargingStation withId(Long generatedId) {
        return new ChargingStation(generatedId, stationCode, locationCode, availableEnergy, activeSessionId);
    }

    public ChargingStation reserve(Long sessionId, Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            throw new ChargingStationUnavailableException();
        }
        Objects.requireNonNull(requestedEnergy, "requested energy is required");
        if (availableEnergy.unit() != requestedEnergy.unit()) {
            throw new EnergyUnitMismatchException();
        }
        if (requestedEnergy.amount().compareTo(availableEnergy.amount()) > 0) {
            throw new InsufficientEnergyException();
        }
        if (sessionId == null || sessionId <= 0) {
            throw new IllegalArgumentException("session id must be positive");
        }
        return new ChargingStation(id, stationCode, locationCode,
                availableEnergy.subtract(requestedEnergy), sessionId);
    }

    public Long id() {
        return id;
    }

    public StationCode stationCode() {
        return stationCode;
    }

    public String locationCode() {
        return locationCode;
    }

    public Energy availableEnergy() {
        return availableEnergy;
    }

    public Long activeSessionId() {
        return activeSessionId;
    }

    public StationStatus stationStatus() {
        return availableEnergy.amount().signum() > 0 && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return stationStatus() == StationStatus.AVAILABLE;
    }
}
