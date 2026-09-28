package com.assurance.platform.risk;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface RiskAlertRepository extends JpaRepository<RiskAlert, UUID> {
    List<RiskAlert> findAllByOrganizationIdOrderByDetectedAtDesc(UUID organizationId);
    long countByOrganizationIdAndSeverity(UUID organizationId, RiskSeverity severity);
    long countByOrganizationIdAndStatus(UUID organizationId, RiskStatus status);
}
