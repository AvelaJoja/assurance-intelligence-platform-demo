package com.assurance.platform.investigation;

import com.assurance.platform.organization.Organization;
import com.assurance.platform.risk.RiskAlert;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="investigations")
public class Investigation {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="organization_id", nullable=false) private Organization organization;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="risk_alert_id", nullable=false) private RiskAlert riskAlert;
    @Column(nullable=false) private String status="OPEN";
    @Column(nullable=false, length=200) private String title;
    @Column(columnDefinition="TEXT") private String notes;
    @Column(nullable=false) private Instant createdAt=Instant.now();
    private Instant closedAt;

    public UUID getId(){return id;}
    public Organization getOrganization(){return organization;}
    public void setOrganization(Organization v){organization=v;}
    public RiskAlert getRiskAlert(){return riskAlert;}
    public void setRiskAlert(RiskAlert v){riskAlert=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getNotes(){return notes;}
    public void setNotes(String v){notes=v;}
    public Instant getCreatedAt(){return createdAt;}
    public Instant getClosedAt(){return closedAt;}
    public void setClosedAt(Instant v){closedAt=v;}
}
