package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for station persistence entities.
 *
 * @author RSSint
 */
public interface SpringDataChargingStationRepository extends JpaRepository<ChargingStationEntity, Long> {
}
