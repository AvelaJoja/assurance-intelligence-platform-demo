package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.investigation.Investigation;
import com.assurance.platform.risk.*;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

@Route(value="investigations", layout=MainLayout.class)
@RolesAllowed({"OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY"})
@PageTitle("Investigations | Assurance Intelligence")
public class InvestigationsView extends VerticalLayout {
    public InvestigationsView(PlatformService service) {
        setPadding(true);
        add(header("Investigations","Convert risk alerts into controlled human review."));
        ComboBox<RiskAlert> alerts=new ComboBox<>("Risk alert");
        alerts.setItems(service.alerts.findAllByOrganizationIdOrderByDetectedAtDesc(service.demoOrg().getId()));
        alerts.setItemLabelGenerator(RiskAlert::getTitle);
        TextField title=new TextField("Investigation title");
        TextArea notes=new TextArea("Initial assessment");
        Button create=new Button("Create investigation",e -> {
            if(alerts.getValue()==null){Notification.show("Select an alert"); return;}
            service.createInvestigation(alerts.getValue(), title.getValue(), notes.getValue());
            Notification.show("Investigation created");
            grid.getDataProvider().refreshAll();
        });
        Grid<Investigation> grid=new Grid<>(Investigation.class,false);
        grid.addColumn(Investigation::getTitle).setHeader("Investigation");
        grid.addColumn(Investigation::getStatus).setHeader("Status");
        grid.addColumn(i->i.getRiskAlert().getSeverity().name()).setHeader("Risk");
        grid.setItems(service.investigations.findAllByOrganizationIdOrderByCreatedAtDesc(service.demoOrg().getId()));
        grid.setHeight("430px");
        add(new HorizontalLayout(alerts,title,create),notes,grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
