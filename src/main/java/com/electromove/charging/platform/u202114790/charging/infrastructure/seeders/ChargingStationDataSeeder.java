package com.electromove.charging.platform.u202114790.charging.infrastructure.seeders;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.StationCode;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the initial station catalog only when it is empty.
 *
 * @author RSSint
 */
@Component
public class ChargingStationDataSeeder {
    private final ChargingStationRepository stationRepository;

    public ChargingStationDataSeeder(ChargingStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedStations() {
        if (!stationRepository.isEmpty()) {
            return;
        }

        List<ChargingStation> stations = List.of(
                station("EM-200001", "LIM01", "80", EnergyUnit.KWH),
                station("EM-200002", "LIM02", "120000", EnergyUnit.WH),
                station("EM-200003", "LIM03", "0", EnergyUnit.KWH),
                station("EM-200004", "LIM04", "65.5", EnergyUnit.KWH)
        );
        stations.forEach(stationRepository::save);
    }

    private ChargingStation station(String stationCode, String locationCode, String amount, EnergyUnit unit) {
        return ChargingStation.create(new StationCode(stationCode), locationCode,
                new Energy(new BigDecimal(amount), unit));
    }
}
