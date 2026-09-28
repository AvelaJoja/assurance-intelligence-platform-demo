package com.assurance.platform.investigation;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface InvestigationRepository extends JpaRepository<Investigation, UUID> {
    List<Investigation> findAllByOrganizationIdOrderByCreatedAtDesc(UUID organizationId);
}
