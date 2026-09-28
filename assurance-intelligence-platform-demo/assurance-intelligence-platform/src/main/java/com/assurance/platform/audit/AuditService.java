package com.assurance.platform.audit;

import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
public class AuditService {
    private final AuditEventRepository repository;

    public AuditService(AuditEventRepository repository) {
        this.repository = repository;
    }

    public void record(String type, UUID userId, UUID orgId, String role,
                       String resourceType, UUID resourceId, String action, String metadata) {
        AuditEvent e = new AuditEvent();
        e.setEventType(type);
        e.setTimestamp(Instant.now());
        e.setUserId(userId);
        e.setOrganizationId(orgId);
        e.setRoleContext(role);
        e.setResourceType(resourceType);
        e.setResourceId(resourceId);
        e.setAction(action);
        e.setMetadata(metadata);
        repository.save(e);
    }
}
