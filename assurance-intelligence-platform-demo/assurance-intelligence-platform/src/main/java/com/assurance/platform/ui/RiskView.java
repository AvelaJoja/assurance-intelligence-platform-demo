package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.risk.*;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.router.*;

@Route(value="risks", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY"})
@PageTitle("Risk Intelligence | Assurance Intelligence")
public class RiskView extends VerticalLayout {
    public RiskView(PlatformService service) {
        setPadding(true);
        add(header("Risk Intelligence","Prioritised, explainable exceptions requiring human review."));
        Grid<RiskAlert> grid=new Grid<>(RiskAlert.class,false);
        grid.addColumn(RiskAlert::getRuleCode).setHeader("Rule");
        grid.addColumn(a->a.getCategory().name()).setHeader("Category");
        grid.addColumn(a->a.getSeverity().name()).setHeader("Severity");
        grid.addColumn(a->a.getRiskScore()).setHeader("Score");
        grid.addColumn(a->a.getStatus().name()).setHeader("Status");
        grid.addColumn(RiskAlert::getTitle).setHeader("Alert");
        grid.setItems(service.alerts.findAllByOrganizationIdOrderByDetectedAtDesc(service.demoOrg().getId()));
        grid.addItemClickListener(e -> {
            RiskAlert a=e.getItem();
            Notification.show(a.getTitle()+" — "+a.getExplanation(), 6000, Notification.Position.MIDDLE);
        });
        grid.setHeight("560px");
        add(grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
