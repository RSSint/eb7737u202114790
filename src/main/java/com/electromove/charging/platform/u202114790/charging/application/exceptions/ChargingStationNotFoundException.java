package com.electromove.charging.platform.u202114790.charging.application.exceptions;

/**
 * Raised when a session references a station that does not exist.
 *
 * @author RSSint
 */
public class ChargingStationNotFoundException extends RuntimeException {
    public ChargingStationNotFoundException(Long stationId) {
        super("charging station not found: " + stationId);
    }
}
