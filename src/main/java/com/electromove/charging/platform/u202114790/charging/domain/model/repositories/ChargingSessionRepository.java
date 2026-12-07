package com.electromove.charging.platform.u202114790.charging.domain.model.repositories;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingSession;

/**
 * Persistence port for charging session aggregates.
 *
 * @author RSSint
 */
public interface ChargingSessionRepository {
    ChargingSession save(ChargingSession session);
}
