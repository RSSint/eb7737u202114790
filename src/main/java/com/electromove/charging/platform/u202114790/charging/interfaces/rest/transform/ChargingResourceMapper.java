package com.electromove.charging.platform.u202114790.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202114790.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202114790.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/**
 * Translates flat API resources to and from domain types.
 *
 * @author RSSint
 */
@Component
public class ChargingResourceMapper {
    private static final DateTimeFormatter REQUESTED_AT_FORMAT = DateTimeFormatter
            .ofPattern("uuuu-MM-dd HH:mm:ss")
            .withResolverStyle(ResolverStyle.STRICT);

    public CreateChargingSessionCommand toCommand(CreateChargingSessionResource resource) {
        LocalDateTime requestedAt = LocalDateTime.parse(resource.requestedAt(), REQUESTED_AT_FORMAT);
        Energy requestedEnergy = new Energy(resource.requestedEnergyAmount(),
                EnergyUnit.valueOf(resource.requestedEnergyUnit()));
        return new CreateChargingSessionCommand(resource.stationId(),
                new VehiclePlate(resource.vehiclePlate()), requestedEnergy, requestedAt);
    }

    public ChargingSessionResource toResource(ChargingSession session) {
        return new ChargingSessionResource(session.id(), session.stationId(), session.vehiclePlate().value(),
                session.requestedEnergy().amount(), session.requestedEnergy().unit().name(),
                session.sessionStatus(), REQUESTED_AT_FORMAT.format(session.requestedAt()));
    }

    public ChargingStationResource toResource(ChargingStation station) {
        return new ChargingStationResource(station.id(), station.stationCode().value(), station.locationCode(),
                station.availableEnergy().amount(), station.availableEnergy().unit().name(),
                station.activeSessionId(), station.stationStatus());
    }
}

