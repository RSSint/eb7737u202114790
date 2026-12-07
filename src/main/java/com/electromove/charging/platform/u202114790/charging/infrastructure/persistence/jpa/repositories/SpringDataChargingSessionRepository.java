package com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202114790.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for session persistence entities.
 *
 * @author RSSint
 */
public interface SpringDataChargingSessionRepository extends JpaRepository<ChargingSessionEntity, Long> {
}
