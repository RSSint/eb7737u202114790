package com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Immutable amount of energy, normalized to the DECIMAL(15,2) persistence scale.
 *
 * @author RSSint
 */
public record Energy(BigDecimal amount, EnergyUnit unit) {

    public Energy {
        Objects.requireNonNull(amount, "amount is required");
        Objects.requireNonNull(unit, "unit is required");
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }

        try {
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("amount must have at most two decimal places", exception);
        }
        if (amount.precision() > 15) {
            throw new IllegalArgumentException("amount exceeds DECIMAL(15,2)");
        }
    }

    public Energy subtract(Energy other) {
        Objects.requireNonNull(other, "other energy is required");
        if (unit != other.unit) {
            throw new IllegalArgumentException("energy units must match");
        }

        BigDecimal difference = amount.subtract(other.amount);
        if (difference.signum() < 0) {
            throw new IllegalArgumentException("energy result must not be negative");
        }
        return new Energy(difference, unit);
    }
}
