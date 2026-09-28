package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.evidence.Evidence;
import com.assurance.platform.investigation.Investigation;
import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.*;

@Route(value="evidence", layout=MainLayout.class)
@RolesAllowed({"OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY"})
@PageTitle("Evidence | Assurance Intelligence")
public class EvidenceView extends VerticalLayout {
    public EvidenceView(PlatformService service) {
        setPadding(true);
        add(header("Evidence","Maintain traceable support for investigation conclusions."));
        ComboBox<Investigation> inv=new ComboBox<>("Investigation");
        inv.setItems(service.investigations.findAllByOrganizationIdOrderByCreatedAtDesc(service.demoOrg().getId()));
        inv.setItemLabelGenerator(Investigation::getTitle);
        TextField title=new TextField("Evidence title");
        TextArea desc=new TextArea("Description");
        TextField source=new TextField("Source");
        Button add=new Button("Add evidence",e->{
            if(inv.getValue()==null){Notification.show("Select an investigation");return;}
            service.addEvidence(inv.getValue(),title.getValue(),desc.getValue(),source.getValue());
            Notification.show("Evidence captured");
            grid.getDataProvider().refreshAll();
        });
        Grid<Evidence> grid=new Grid<>(Evidence.class,false);
        grid.addColumn(Evidence::getTitle).setHeader("Evidence");
        grid.addColumn(Evidence::getSource).setHeader("Source");
        grid.addColumn(Evidence::getDescription).setHeader("Description");
        grid.setItems(service.evidence.findAll());
        grid.setHeight("430px");
        add(new HorizontalLayout(inv,title,source,add),desc,grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
