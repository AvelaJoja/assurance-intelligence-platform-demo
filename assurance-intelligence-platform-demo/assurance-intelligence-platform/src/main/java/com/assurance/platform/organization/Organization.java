package com.assurance.platform.organization;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="organizations")
public class Organization {
    @Id @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;
    @Column(nullable=false, unique=true, length=100)
    private String code;
    @Column(nullable=false, length=200)
    private String name;
    @Column(nullable=false)
    private boolean active = true;
    @Column(nullable=false)
    private Instant createdAt = Instant.now();

    public UUID getId(){return id;}
    public String getCode(){return code;}
    public void setCode(String v){code=v;}
    public String getName(){return name;}
    public void setName(String v){name=v;}
    public boolean isActive(){return active;}
    public void setActive(boolean v){active=v;}
    public Instant getCreatedAt(){return createdAt;}
}
