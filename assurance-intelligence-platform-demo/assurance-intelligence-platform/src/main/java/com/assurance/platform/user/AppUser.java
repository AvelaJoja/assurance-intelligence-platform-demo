package com.assurance.platform.user;

import com.assurance.platform.organization.Organization;
import com.assurance.platform.security.Role;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="app_users", indexes={
    @Index(name="idx_app_user_email", columnList="email"),
    @Index(name="idx_app_user_org", columnList="organization_id")
})
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;
    @Column(nullable=false) private String firstName;
    @Column(nullable=false) private String lastName;
    @Column(nullable=false, unique=true) private String email;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="organization_id", nullable=false)
    private Organization organization;
    @Column(nullable=false) private boolean active=true;
    @Column(nullable=false) private boolean mfaEnabled=false;
    @Column(nullable=false) private Instant createdAt=Instant.now();

    public UUID getId(){return id;}
    public String getFirstName(){return firstName;}
    public void setFirstName(String v){firstName=v;}
    public String getLastName(){return lastName;}
    public void setLastName(String v){lastName=v;}
    public String getEmail(){return email;}
    public void setEmail(String v){email=v;}
    public Role getRole(){return role;}
    public void setRole(Role v){role=v;}
    public Organization getOrganization(){return organization;}
    public void setOrganization(Organization v){organization=v;}
    public boolean isActive(){return active;}
    public void setActive(boolean v){active=v;}
    public boolean isMfaEnabled(){return mfaEnabled;}
    public void setMfaEnabled(boolean v){mfaEnabled=v;}
    public Instant getCreatedAt(){return createdAt;}
}
