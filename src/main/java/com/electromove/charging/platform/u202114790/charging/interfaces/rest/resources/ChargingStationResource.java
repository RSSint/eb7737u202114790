package com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.StationStatus;

import java.math.BigDecimal;

/**
 * Public station response with calculated availability and no persistence metadata.
 *
 * @author RSSint
 */
public record ChargingStationResource(Long id, String stationCode, String locationCode,
                                      BigDecimal availableEnergyAmount, String availableEnergyUnit,
                                      Long activeSessionId, StationStatus stationStatus) {
}
