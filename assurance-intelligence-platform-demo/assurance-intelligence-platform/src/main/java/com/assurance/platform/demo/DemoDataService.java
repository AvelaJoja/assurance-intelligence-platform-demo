package com.assurance.platform.demo;

import com.assurance.platform.organization.*;
import com.assurance.platform.user.*;
import com.assurance.platform.security.Role;
import com.assurance.platform.transaction.*;
import com.assurance.platform.risk.*;
import com.assurance.platform.investigation.*;
import com.assurance.platform.evidence.*;
import com.assurance.platform.finding.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DemoDataService implements CommandLineRunner {

    private final OrganizationRepository organizations;
    private final AppUserRepository users;
    private final TransactionRepository transactions;
    private final RiskAlertRepository alerts;
    private final InvestigationRepository investigations;
    private final EvidenceRepository evidence;
    private final FindingRepository findings;

    public DemoDataService(OrganizationRepository organizations, AppUserRepository users,
                           TransactionRepository transactions, RiskAlertRepository alerts,
                           InvestigationRepository investigations, EvidenceRepository evidence,
                           FindingRepository findings) {
        this.organizations=organizations; this.users=users; this.transactions=transactions;
        this.alerts=alerts; this.investigations=investigations; this.evidence=evidence; this.findings=findings;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (organizations.count() > 0) return;

        Organization org = new Organization();
        org.setCode("DEMO-ESKOM");
        org.setName("Assurance Demo Organisation");
        organizations.save(org);

        seedUser("Demo", "Owner", "owner@demo.local", Role.OWNER, org);
        seedUser("Platform", "Admin", "admin@demo.local", Role.PLATFORM_ADMIN, org);
        seedUser("Assurance", "Admin", "assurance@demo.local", Role.ASSURANCE_ADMIN, org);
        seedUser("Audit", "Manager", "manager@demo.local", Role.AUDIT_MANAGER, org);
        seedUser("Senior", "Auditor", "auditor@demo.local", Role.AUDITOR, org);
        seedUser("Case", "Investigator", "investigator@demo.local", Role.INVESTIGATOR, org);
        seedUser("Executive", "Management", "management@demo.local", Role.MANAGEMENT, org);
        seedUser("Data", "Engineer", "data@demo.local", Role.DATA_ENGINEER, org);
        seedUser("Security", "Admin", "security@demo.local", Role.SECURITY_ADMIN, org);
        seedUser("Read", "Only", "readonly@demo.local", Role.READ_ONLY, org);

        tx(org,"TX-1001","SUP-001","Alpha Engineering","INV-1001","2026-08-03",12500,"Maintenance","PAID");
        tx(org,"TX-1002","SUP-001","Alpha Engineering","INV-1001","2026-08-03",12500,"Maintenance","PAID");
        tx(org,"TX-1003","SUP-002","Beta Industrial","INV-2001","2026-08-04",24000,"Electrical","PAID");
        tx(org,"TX-1004","SUP-002","Beta Industrial","INV-2002","2026-08-04",26000,"Electrical","PAID");
        tx(org,"TX-1005","SUP-002","Beta Industrial","INV-2003","2026-08-04",28000,"Electrical","PAID");
        tx(org,"TX-1006","SUP-003","Gamma Services","INV-3001","2026-08-08",95000,"Consulting","PAID");
        tx(org,"TX-1007","SUP-003","Gamma Services","INV-3002","2026-08-11",11000,"Consulting","PAID");
        tx(org,"TX-1008","SUP-004","Delta Logistics","INV-4001","2026-08-15",18500,"Logistics","PAID");
        tx(org,"TX-1009","SUP-004","Delta Logistics","INV-4002","2026-08-18",21000,"Logistics","PAID");
        tx(org,"TX-1010","SUP-005","Epsilon Facilities","INV-5001","2026-08-22",17500,"Facilities","PAID");
        tx(org,"TX-1011","SUP-005","Epsilon Facilities","INV-5002","2026-08-23",19000,"Facilities","PAID");
    }

    private void seedUser(String first, String last, String email, Role role, Organization org) {
        AppUser u=new AppUser(); u.setFirstName(first); u.setLastName(last); u.setEmail(email);
        u.setRole(role); u.setOrganization(org); users.save(u);
    }

    private void tx(Organization o,String n,String sc,String sn,String inv,String date,double amount,String cat,String status) {
        TransactionRecord t=new TransactionRecord(); t.setOrganization(o); t.setTransactionNumber(n);
        t.setSupplierCode(sc); t.setSupplierName(sn); t.setInvoiceNumber(inv);
        t.setTransactionDate(LocalDate.parse(date)); t.setAmount(BigDecimal.valueOf(amount));
        t.setCategory(cat); t.setStatus(status); transactions.save(t);
    }
}
