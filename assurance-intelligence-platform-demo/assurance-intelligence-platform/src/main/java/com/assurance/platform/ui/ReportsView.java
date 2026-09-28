package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.*;

@Route(value="reports", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY"})
@PageTitle("Reports | Assurance Intelligence")
public class ReportsView extends VerticalLayout {
    public ReportsView(PlatformService service) {
        setPadding(true);
        add(header("Assurance Reporting","Management-ready summaries with traceable risk and finding data."));
        Div card=new Div(); card.addClassName("section-card");
        card.add(new H3("Current assurance summary"));
        card.add(new Paragraph("Use the export button to generate the current demo summary as CSV."));
        Button export=new Button("Export assurance summary", e -> {
            String data=service.reportCsv();
            UI.getCurrent().getPage().executeJs(
                "const b=new Blob([$0],{type:'text/csv'});const a=document.createElement('a');a.href=URL.createObjectURL(b);a.download='assurance-summary.csv';a.click();",
                data);
        });
        card.add(export);
        add(card);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
