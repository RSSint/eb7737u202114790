package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.repositories.SpringDataChargingSessionRepository;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;
import org.springframework.stereotype.Repository;

/**
 * Maps charging session aggregates to JPA entities and returns generated identifiers.
 *
 * @author RSSint
 */
@Repository
public class ChargingSessionRepositoryAdapter implements ChargingSessionRepository {
    private final SpringDataChargingSessionRepository repository;

    public ChargingSessionRepositoryAdapter(SpringDataChargingSessionRepository repository) {
        this.repository = repository;
    }

    @Override
    public ChargingSession save(ChargingSession session) {
        ChargingSessionEntity entity = new ChargingSessionEntity();
        entity.setStationId(session.stationId());
        entity.setVehiclePlate(session.vehiclePlate().value());
        entity.setRequestedEnergyAmount(session.requestedEnergy().amount());
        entity.setRequestedEnergyUnit(session.requestedEnergy().unit());
        entity.setSessionStatus(session.sessionStatus());
        entity.setRequestedAt(session.requestedAt());
        ChargingSessionEntity saved = repository.saveAndFlush(entity);
        return ChargingSession.rehydrate(saved.getId(), session.stationId(),
                new VehiclePlate(saved.getVehiclePlate()),
                new Energy(saved.getRequestedEnergyAmount(), saved.getRequestedEnergyUnit()),
                saved.getSessionStatus(), saved.getRequestedAt());
    }
}
