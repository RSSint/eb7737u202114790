package com.electromove.charging.platform.u202114790.charging.domain.model.exceptions;

/**
 * Signals that a station cannot reserve its single connector.
 *
 * @author RSSint
 */
public class ChargingStationUnavailableException extends RuntimeException {
    public ChargingStationUnavailableException() {
        super("station is unavailable");
    }
}
