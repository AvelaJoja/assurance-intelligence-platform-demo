package com.assurance.platform.audit;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="audit_events", indexes={
    @Index(name="idx_audit_ts", columnList="timestamp"),
    @Index(name="idx_audit_org", columnList="organization_id")
})
public class AuditEvent {
    @Id @GeneratedValue(strategy=GenerationType.UUID)
    private UUID eventId;
    @Column(nullable=false, updatable=false) private String eventType;
    @Column(nullable=false, updatable=false) private Instant timestamp;
    @Column(nullable=false, updatable=false) private UUID userId;
    @Column(nullable=false, updatable=false) private UUID organizationId;
    @Column(nullable=false, updatable=false) private String roleContext;
    @Column(updatable=false) private String resourceType;
    @Column(updatable=false) private UUID resourceId;
    @Column(nullable=false, updatable=false) private String action;
    @Column(columnDefinition="TEXT", updatable=false) private String metadata;

    public UUID getEventId(){return eventId;}
    public String getEventType(){return eventType;}
    public void setEventType(String v){eventType=v;}
    public Instant getTimestamp(){return timestamp;}
    public void setTimestamp(Instant v){timestamp=v;}
    public UUID getUserId(){return userId;}
    public void setUserId(UUID v){userId=v;}
    public UUID getOrganizationId(){return organizationId;}
    public void setOrganizationId(UUID v){organizationId=v;}
    public String getRoleContext(){return roleContext;}
    public void setRoleContext(String v){roleContext=v;}
    public String getResourceType(){return resourceType;}
    public void setResourceType(String v){resourceType=v;}
    public UUID getResourceId(){return resourceId;}
    public void setResourceId(UUID v){resourceId=v;}
    public String getAction(){return action;}
    public void setAction(String v){action=v;}
    public String getMetadata(){return metadata;}
    public void setMetadata(String v){metadata=v;}
}
