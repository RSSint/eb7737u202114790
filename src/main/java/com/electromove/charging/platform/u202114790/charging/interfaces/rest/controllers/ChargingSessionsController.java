package com.electromove.charging.platform.u202114790.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202114790.charging.application.commandservices.CreateChargingSessionService;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.transform.ChargingResourceMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Command endpoint for registering charging sessions.
 *
 * @author RSSint
 */
@RestController
@RequestMapping("/api/v1/charging-sessions")
@Tag(name = "Charging Sessions", description = "Reserves station energy and a connector")
public class ChargingSessionsController {
    private final CreateChargingSessionService createChargingSessionService;
    private final ChargingResourceMapper mapper;

    public ChargingSessionsController(CreateChargingSessionService createChargingSessionService,
                                      ChargingResourceMapper mapper) {
        this.createChargingSessionService = createChargingSessionService;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Create charging session", description = "Reserves energy at an eligible station")
    public ResponseEntity<ChargingSessionResource> create(@Valid @RequestBody CreateChargingSessionResource request) {
        var command = mapper.toCommand(request);
        var session = createChargingSessionService.handle(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResource(session));
    }
}

