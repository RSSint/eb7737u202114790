package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.StationCode;
import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.repositories.SpringDataChargingStationRepository;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Maps charging station aggregates to managed JPA entities.
 *
 * @author RSSint
 */
@Repository
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {
    private final SpringDataChargingStationRepository repository;

    public ChargingStationRepositoryAdapter(SpringDataChargingStationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ChargingStation> findById(Long stationId) {
        return repository.findById(stationId).map(this::toDomain);
    }

    @Override
    public List<ChargingStation> findAll() {
        return repository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public ChargingStation save(ChargingStation station) {
        ChargingStationEntity entity = station.id() == null
                ? new ChargingStationEntity()
                : repository.findById(station.id()).orElseThrow();
        entity.setStationCode(station.stationCode().value());
        entity.setLocationCode(station.locationCode());
        entity.setAvailableEnergyAmount(station.availableEnergy().amount());
        entity.setAvailableEnergyUnit(station.availableEnergy().unit());
        entity.setActiveSessionId(station.activeSessionId());
        return toDomain(repository.saveAndFlush(entity));
    }

    @Override
    public boolean isEmpty() {
        return repository.count() == 0;
    }

    private ChargingStation toDomain(ChargingStationEntity entity) {
        return ChargingStation.rehydrate(entity.getId(), new StationCode(entity.getStationCode()),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergyAmount(), entity.getAvailableEnergyUnit()),
                entity.getActiveSessionId());
    }
}
