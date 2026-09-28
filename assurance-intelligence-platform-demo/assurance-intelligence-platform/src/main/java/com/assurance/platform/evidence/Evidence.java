package com.assurance.platform.evidence;

import com.assurance.platform.investigation.Investigation;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="evidence")
public class Evidence {
    @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="investigation_id", nullable=false) private Investigation investigation;
    @Column(nullable=false) private String title;
    @Column(columnDefinition="TEXT", nullable=false) private String description;
    @Column(nullable=false) private String source;
    @Column(nullable=false) private Instant createdAt=Instant.now();

    public UUID getId(){return id;}
    public Investigation getInvestigation(){return investigation;}
    public void setInvestigation(Investigation v){investigation=v;}
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getDescription(){return description;}
    public void setDescription(String v){description=v;}
    public String getSource(){return source;}
    public void setSource(String v){source=v;}
    public Instant getCreatedAt(){return createdAt;}
}
