package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202114790.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202114790.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u202114790.shared.infrastructure.persistence.jpa.AuditablePersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA representation of the charging session aggregate.
 *
 * @author RSSint
 */
@Entity
@Table(name = "charging_sessions")
public class ChargingSessionEntity extends AuditablePersistenceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "vehicle_plate", nullable = false, length = 6)
    private String vehiclePlate;

    @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_energy_unit", nullable = false, length = 3)
    private EnergyUnit requestedEnergyUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 16)
    private SessionStatus sessionStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;

    protected ChargingSessionEntity() {
    }

    public Long getId() {
        return id;
    }

    public Long getStationId() {
        return stationId;
    }

    public void setStationId(Long stationId) {
        this.stationId = stationId;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public void setVehiclePlate(String vehiclePlate) {
        this.vehiclePlate = vehiclePlate;
    }

    public BigDecimal getRequestedEnergyAmount() {
        return requestedEnergyAmount;
    }

    public void setRequestedEnergyAmount(BigDecimal requestedEnergyAmount) {
        this.requestedEnergyAmount = requestedEnergyAmount;
    }

    public EnergyUnit getRequestedEnergyUnit() {
        return requestedEnergyUnit;
    }

    public void setRequestedEnergyUnit(EnergyUnit requestedEnergyUnit) {
        this.requestedEnergyUnit = requestedEnergyUnit;
    }

    public SessionStatus getSessionStatus() {
        return sessionStatus;
    }

    public void setSessionStatus(SessionStatus sessionStatus) {
        this.sessionStatus = sessionStatus;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(LocalDateTime requestedAt) {
        this.requestedAt = requestedAt;
    }
}
