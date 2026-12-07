package com.electromove.charging.platform.u202114790.charging.domain.model.exceptions;

/**
 * Signals that requested and available energy use different units.
 *
 * @author RSSint
 */
public class EnergyUnitMismatchException extends RuntimeException {
    public EnergyUnitMismatchException() {
        super("energy units must match");
    }
}
