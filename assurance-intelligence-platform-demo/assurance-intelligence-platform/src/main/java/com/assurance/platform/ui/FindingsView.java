package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.finding.Finding;
import com.assurance.platform.investigation.Investigation;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

@Route(value="findings", layout=MainLayout.class)
@RolesAllowed({"OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY"})
@PageTitle("Findings | Assurance Intelligence")
public class FindingsView extends VerticalLayout {
    public FindingsView(PlatformService service) {
        setPadding(true);
        add(header("Findings & Management Action","Move reviewed exceptions into controlled assurance outcomes."));
        ComboBox<Investigation> inv=new ComboBox<>("Investigation");
        inv.setItems(service.investigations.findAllByOrganizationIdOrderByCreatedAtDesc(service.demoOrg().getId()));
        inv.setItemLabelGenerator(Investigation::getTitle);
        TextField title=new TextField("Finding title");
        TextField classification=new TextField("Classification");
        TextArea conclusion=new TextArea("Conclusion");
        TextArea action=new TextArea("Management action");
        Button create=new Button("Create finding",e->{
            if(inv.getValue()==null){Notification.show("Select an investigation");return;}
            service.addFinding(inv.getValue(),classification.getValue(),title.getValue(),conclusion.getValue(),action.getValue());
            Notification.show("Finding created");
            grid.getDataProvider().refreshAll();
        });
        Grid<Finding> grid=new Grid<>(Finding.class,false);
        grid.addColumn(Finding::getTitle).setHeader("Finding");
        grid.addColumn(Finding::getClassification).setHeader("Classification");
        grid.addColumn(Finding::getStatus).setHeader("Status");
        grid.addColumn(Finding::getConclusion).setHeader("Conclusion");
        grid.setItems(service.findings.findAllByInvestigation_Organization_IdOrderByCreatedAtDesc(service.demoOrg().getId()));
        grid.setHeight("430px");
        add(new HorizontalLayout(inv,title,classification,create),conclusion,action,grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
