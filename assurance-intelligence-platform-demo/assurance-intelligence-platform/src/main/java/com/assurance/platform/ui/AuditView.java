package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.audit.AuditEvent;
import com.assurance.platform.audit.AuditEventRepository;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

@Route(value="audit", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN", "AUDIT_MANAGER"})
@PageTitle("Audit Trail | Assurance Intelligence")
public class AuditView extends VerticalLayout {
    public AuditView(AuditEventRepository repo, PlatformService service) {
        setPadding(true);
        add(header("Audit Trail","Append-oriented event history for accountability and traceability."));
        Grid<AuditEvent> grid=new Grid<>(AuditEvent.class,false);
        grid.addColumn(AuditEvent::getTimestamp).setHeader("Timestamp");
        grid.addColumn(AuditEvent::getEventType).setHeader("Event");
        grid.addColumn(AuditEvent::getAction).setHeader("Action");
        grid.addColumn(AuditEvent::getRoleContext).setHeader("Role");
        grid.addColumn(AuditEvent::getMetadata).setHeader("Metadata");
        grid.setItems(repo.findTop100ByOrganizationIdOrderByTimestampDesc(service.demoOrg().getId()));
        grid.setHeight("600px");
        add(grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
