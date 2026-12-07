package com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.SessionStatus;

import java.math.BigDecimal;

/**
 * Public charging session response, excluding audit metadata.
 *
 * @author RSSint
 */
public record ChargingSessionResource(Long id, Long stationId, String vehiclePlate,
                                      BigDecimal requestedEnergyAmount, String requestedEnergyUnit,
                                      SessionStatus sessionStatus, String requestedAt) {
}
