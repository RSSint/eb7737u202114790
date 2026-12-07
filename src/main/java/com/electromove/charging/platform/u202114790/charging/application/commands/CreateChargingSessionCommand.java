package com.electromove.charging.platform.u202114790.charging.application.commands;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Input required to register a charging session.
 *
 * @author RSSint
 */
public record CreateChargingSessionCommand(Long stationId, VehiclePlate vehiclePlate,
                                           Energy requestedEnergy, LocalDateTime requestedAt) {
}
