package com.electromove.charging.platform.u202114790.charging.domain.model.exceptions;

/**
 * Signals that the station does not have enough energy to satisfy a request.
 *
 * @author RSSint
 */
public class InsufficientEnergyException extends RuntimeException {
    public InsufficientEnergyException() {
        super("requested energy exceeds available energy");
    }
}
