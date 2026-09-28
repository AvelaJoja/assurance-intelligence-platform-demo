package com.assurance.platform.risk;

import com.assurance.platform.organization.Organization;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="risk_alerts", indexes={
    @Index(name="idx_risk_org", columnList="organization_id"),
    @Index(name="idx_risk_severity", columnList="severity"),
    @Index(name="idx_risk_status", columnList="status")
})
public class RiskAlert {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="organization_id", nullable=false) private Organization organization;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private RiskCategory category;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private RiskSeverity severity;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private RiskStatus status=RiskStatus.OPEN;
    @Column(nullable=false) private String ruleCode;
    @Column(nullable=false, length=500) private String title;
    @Column(columnDefinition="TEXT") private String explanation;
    @Column(precision=8, scale=5) private BigDecimal riskScore;
    @Column(nullable=false) private Instant detectedAt=Instant.now();
    private UUID assignedTo;

    public UUID getId(){return id;}
    public Organization getOrganization(){return organization;}
    public void setOrganization(Organization v){organization=v;}
    public RiskCategory getCategory(){return category;}
    public void setCategory(RiskCategory v){category=v;}
    public RiskSeverity getSeverity(){return severity;}
    public void setSeverity(RiskSeverity v){severity=v;}
    public RiskStatus getStatus(){return status;}
    public void setStatus(RiskStatus v){status=v;}
    public String getRuleCode(){return ruleCode;}
    public void setRuleCode(String v){ruleCode=v;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getExplanation(){return explanation;}
    public void setExplanation(String v){explanation=v;}
    public BigDecimal getRiskScore(){return riskScore;}
    public void setRiskScore(BigDecimal v){riskScore=v;}
    public Instant getDetectedAt(){return detectedAt;}
    public UUID getAssignedTo(){return assignedTo;}
    public void setAssignedTo(UUID v){assignedTo=v;}
}
