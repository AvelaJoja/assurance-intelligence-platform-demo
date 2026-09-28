package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.analytics.AnalyticsService;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

@Route(value="analytics", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "DATA_ENGINEER"})
@PageTitle("Analytics | Assurance Intelligence")
public class AnalyticsView extends VerticalLayout {
    public AnalyticsView(AnalyticsService analytics, PlatformService service) {
        setPadding(true);
        add(header("Analytics Engine","Run explainable assurance analytics against the current dataset."));
        Div card=new Div(); card.addClassName("section-card");
        card.add(new H3("Available analytics"));
        card.add(new Paragraph("Duplicate invoice, split transaction, unusual value and weekend payment patterns."));
        Button run=new Button("Run all analytics", e -> {
            int n=analytics.runAll(service.demoOrg(), service.user("owner@demo.local").orElseThrow().getId(), "OWNER");
            Notification.show("Analytics completed. " + n + " risk alerts generated.");
        });
        card.add(run);
        add(card);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
