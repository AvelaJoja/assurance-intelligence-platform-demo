package com.assurance.platform.finding;

import com.assurance.platform.investigation.Investigation;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="findings")
public class Finding {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="investigation_id", nullable=false) private Investigation investigation;
    @Column(nullable=false) private String classification;
    @Column(nullable=false, length=250) private String title;
    @Column(columnDefinition="TEXT", nullable=false) private String conclusion;
    @Column(columnDefinition="TEXT") private String managementAction;
    @Column(nullable=false) private String status="DRAFT";
    @Column(nullable=false) private Instant createdAt=Instant.now();

    public UUID getId(){return id;}
    public Investigation getInvestigation(){return investigation;}
    public void setInvestigation(Investigation v){investigation=v;}
    public String getClassification(){return classification;}
    public void setClassification(String v){classification=v;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getConclusion(){return conclusion;}
    public void setConclusion(String v){conclusion=v;}
    public String getManagementAction(){return managementAction;}
    public void setManagementAction(String v){managementAction=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public Instant getCreatedAt(){return createdAt;}
}
