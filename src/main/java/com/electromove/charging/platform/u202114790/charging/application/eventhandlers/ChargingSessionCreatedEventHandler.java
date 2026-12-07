package com.electromove.charging.platform.u202114790.charging.application.eventhandlers;

import com.electromove.charging.platform.u202114790.charging.application.exceptions.ChargingStationNotFoundException;
import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202114790.charging.domain.model.repositories.ChargingStationRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Reserves station energy synchronously in the session creation transaction.
 *
 * @author RSSint
 */
@Component
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository stationRepository;

    public ChargingSessionCreatedEventHandler(ChargingStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void handle(ChargingSessionCreatedEvent event) {
        ChargingStation station = stationRepository.findById(event.stationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(event.stationId()));
        if (Objects.equals(station.activeSessionId(), event.sessionId())) {
            return;
        }

        stationRepository.save(station.reserve(event.sessionId(), event.requestedEnergy()));
    }
}

