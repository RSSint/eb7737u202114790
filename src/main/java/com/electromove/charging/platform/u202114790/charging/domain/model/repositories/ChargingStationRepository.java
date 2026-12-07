package com.electromove.charging.platform.u202114790.charging.domain.model.repositories;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Persistence port for charging station aggregates.
 *
 * @author RSSint
 */
public interface ChargingStationRepository {
    Optional<ChargingStation> findById(Long stationId);

    List<ChargingStation> findAll();

    ChargingStation save(ChargingStation station);

    boolean isEmpty();
}
