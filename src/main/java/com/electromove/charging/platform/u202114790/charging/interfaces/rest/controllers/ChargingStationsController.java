package com.electromove.charging.platform.u202114790.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202114790.charging.application.queryservices.GetChargingStationsService;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202114790.charging.interfaces.rest.transform.ChargingResourceMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Read-only endpoint for charging stations.
 *
 * @author RSSint
 */
@RestController
@RequestMapping("/api/v1/charging-stations")
@Tag(name = "Charging Stations", description = "Queries charging station energy and availability")
public class ChargingStationsController {
    private final GetChargingStationsService getChargingStationsService;
    private final ChargingResourceMapper mapper;

    public ChargingStationsController(GetChargingStationsService getChargingStationsService,
                                      ChargingResourceMapper mapper) {
        this.getChargingStationsService = getChargingStationsService;
        this.mapper = mapper;
    }

    @GetMapping
    @Operation(summary = "List charging stations", description = "Returns current energy and calculated station status")
    @ApiResponses(@ApiResponse(responseCode = "200", description = "Station list returned"))
    public ResponseEntity<List<ChargingStationResource>> findAll() {
        List<ChargingStationResource> resources = getChargingStationsService.handle().stream()
                .map(mapper::toResource)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
