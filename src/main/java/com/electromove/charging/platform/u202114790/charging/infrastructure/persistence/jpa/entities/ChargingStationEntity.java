package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities;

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
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

import java.math.BigDecimal;

/**
 * JPA representation of the charging station aggregate.
 *
 * @author RSSint
 */
@Entity
@Table(name = "charging_stations", uniqueConstraints =
@UniqueConstraint(name = "uk_charging_stations_station_code", columnNames = "station_code"))
public class ChargingStationEntity extends AuditablePersistenceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_code", nullable = false, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false, length = 64)
    private String locationCode;

    @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_energy_unit", nullable = false, length = 3)
    private EnergyUnit availableEnergyUnit;

    @Column(name = "active_session_id")
    private Long activeSessionId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    protected ChargingStationEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getStationCode() {
        return stationCode;
    }

    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }

    public BigDecimal getAvailableEnergyAmount() {
        return availableEnergyAmount;
    }

    public void setAvailableEnergyAmount(BigDecimal availableEnergyAmount) {
        this.availableEnergyAmount = availableEnergyAmount;
    }

    public EnergyUnit getAvailableEnergyUnit() {
        return availableEnergyUnit;
    }

    public void setAvailableEnergyUnit(EnergyUnit availableEnergyUnit) {
        this.availableEnergyUnit = availableEnergyUnit;
    }

    public Long getActiveSessionId() {
        return activeSessionId;
    }

    public void setActiveSessionId(Long activeSessionId) {
        this.activeSessionId = activeSessionId;
    }

    public Long getVersion() {
        return version;
    }
}
