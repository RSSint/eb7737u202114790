package com.electromove.charging.platform.u202114790.charging.application.queryservices;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Queries current charging station state.
 *
 * @author RSSint
 */
@Service
public class GetChargingStationsService {
    private final ChargingStationRepository stationRepository;

    public GetChargingStationsService(ChargingStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    @Transactional(readOnly = true)
    public List<ChargingStation> handle() {
        return stationRepository.findAll();
    }
}
