package com.assurance.platform.service;

import com.assurance.platform.organization.Organization;
import com.assurance.platform.organization.OrganizationRepository;
import com.assurance.platform.user.*;
import com.assurance.platform.security.Role;
import com.assurance.platform.transaction.*;
import com.assurance.platform.risk.*;
import com.assurance.platform.investigation.*;
import com.assurance.platform.evidence.*;
import com.assurance.platform.finding.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
public class PlatformService {
    public final OrganizationRepository organizations;
    public final AppUserRepository users;
    public final TransactionRepository transactions;
    public final RiskAlertRepository alerts;
    public final InvestigationRepository investigations;
    public final EvidenceRepository evidence;
    public final FindingRepository findings;

    public PlatformService(OrganizationRepository organizations, AppUserRepository users,
                           TransactionRepository transactions, RiskAlertRepository alerts,
                           InvestigationRepository investigations, EvidenceRepository evidence,
                           FindingRepository findings) {
        this.organizations=organizations; this.users=users; this.transactions=transactions;
        this.alerts=alerts; this.investigations=investigations; this.evidence=evidence; this.findings=findings;
    }

    public Organization demoOrg() { return organizations.findByCode("DEMO-ESKOM").orElseThrow(); }

    public Optional<AppUser> user(String email) { return users.findByEmail(email); }

    public Map<String, Long> kpis() {
        UUID o=demoOrg().getId();
        return Map.of(
            "transactions", transactions.countByOrganizationId(o),
            "openRisks", alerts.countByOrganizationIdAndStatus(o, RiskStatus.OPEN),
            "criticalRisks", alerts.countByOrganizationIdAndSeverity(o, RiskSeverity.CRITICAL),
            "investigations", investigations.findAllByOrganizationIdOrderByCreatedAtDesc(o).stream().filter(i->"OPEN".equals(i.getStatus())).count(),
            "findings", findings.findAllByInvestigation_Organization_IdOrderByCreatedAtDesc(o).size()
        );
    }

    @Transactional
    public Investigation createInvestigation(RiskAlert alert, String title, String notes) {
        Investigation i=new Investigation();
        i.setOrganization(alert.getOrganization());
        i.setRiskAlert(alert);
        i.setTitle(title);
        i.setNotes(notes);
        i.setStatus("OPEN");
        alert.setStatus(RiskStatus.UNDER_REVIEW);
        alerts.save(alert);
        return investigations.save(i);
    }

    @Transactional
    public Evidence addEvidence(Investigation investigation, String title, String description, String source) {
        Evidence e=new Evidence(); e.setInvestigation(investigation); e.setTitle(title);
        e.setDescription(description); e.setSource(source); return evidence.save(e);
    }

    @Transactional
    public Finding addFinding(Investigation investigation, String classification, String title,
                              String conclusion, String action) {
        Finding f=new Finding(); f.setInvestigation(investigation); f.setClassification(classification);
        f.setTitle(title); f.setConclusion(conclusion); f.setManagementAction(action);
        f.setStatus("DRAFT"); return findings.save(f);
    }

    public String reportCsv() {
        Organization o=demoOrg();
        StringBuilder b=new StringBuilder();
        b.append("Assurance Intelligence Platform - Demo Assurance Summary\n\n");
        b.append("KPI,Value\n");
        kpis().forEach((k,v)->b.append(k).append(",").append(v).append("\n"));
        b.append("\nRisk Alerts\n");
        b.append("Rule,Category,Severity,Score,Status,Title,Detected At\n");
        alerts.findAllByOrganizationIdOrderByDetectedAtDesc(o.getId()).forEach(a ->
            b.append(csv(a.getRuleCode())).append(",")
             .append(csv(a.getCategory().name())).append(",")
             .append(csv(a.getSeverity().name())).append(",")
             .append(a.getRiskScore()).append(",")
             .append(csv(a.getStatus().name())).append(",")
             .append(csv(a.getTitle())).append(",")
             .append(a.getDetectedAt()).append("\n"));
        return b.toString();
    }

    private String csv(Object v) {
        String s=String.valueOf(v).replace("\"","\"\"");
        return "\"" + s + "\"";
    }
}
