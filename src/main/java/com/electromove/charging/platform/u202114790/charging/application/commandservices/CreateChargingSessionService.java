package com.electromove.charging.platform.u202114790.charging.application.commandservices;

import com.electromove.charging.platform.u202114790.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202114790.charging.application.exceptions.ChargingStationNotFoundException;
import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202114790.charging.domain.model.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingStationRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Coordinates validation, persistence, and synchronous session event publication.
 *
 * @author RSSint
 */
@Service
public class CreateChargingSessionService {
    private final ChargingStationRepository stationRepository;
    private final ChargingSessionRepository sessionRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CreateChargingSessionService(ChargingStationRepository stationRepository,
                                        ChargingSessionRepository sessionRepository,
                                        ApplicationEventPublisher eventPublisher) {
        this.stationRepository = stationRepository;
        this.sessionRepository = sessionRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public ChargingSession handle(CreateChargingSessionCommand command) {
        ChargingSession pendingSession = ChargingSession.pending(command.stationId(), command.vehiclePlate(),
                command.requestedEnergy(), command.requestedAt());

        ChargingStation station = stationRepository.findById(command.stationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(command.stationId()));
        validateReservation(station, pendingSession);

        ChargingSession savedSession = sessionRepository.save(pendingSession);
        eventPublisher.publishEvent(new ChargingSessionCreatedEvent(savedSession.stationId(), savedSession.id(),
                savedSession.requestedEnergy(), savedSession.requestedAt()));
        return savedSession;
    }

    private void validateReservation(ChargingStation station, ChargingSession session) {
        if (!station.isEligibleForCharging()) {
            throw new ChargingStationUnavailableException();
        }
        if (station.availableEnergy().unit() != session.requestedEnergy().unit()) {
            throw new EnergyUnitMismatchException();
        }
        if (session.requestedEnergy().amount().compareTo(station.availableEnergy().amount()) > 0) {
            throw new InsufficientEnergyException();
        }
    }
}
