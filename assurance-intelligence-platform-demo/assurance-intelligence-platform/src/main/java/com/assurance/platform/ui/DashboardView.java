package com.assurance.platform.ui;

import com.assurance.platform.service.PlatformService;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Map;

@Route(value="", layout=MainLayout.class)
@PageTitle("Dashboard | Assurance Intelligence")
public class DashboardView extends VerticalLayout {
    public DashboardView(PlatformService service) {
        setPadding(true); setSpacing(true);
        add(new Div(){{
            addClassName("premium-header");
            H2 h=new H2("Assurance Command Centre");
            h.addClassName("premium-title");
            Paragraph p=new Paragraph("Continuous visibility across data, analytics, risks, investigations and findings.");
            p.addClassName("premium-subtitle");
            add(h,p);
        }});

        Map<String,Long> k=service.kpis();
        Div grid=new Div(); grid.addClassName("kpi-grid");
        k.forEach((label,value)->{
            Div card=new Div(); card.addClassName("kpi");
            Span l=new Span(label); l.addClassName("kpi-label");
            Div v=new Div(); v.setText(String.valueOf(value)); v.addClassName("kpi-value");
            card.add(l,v); grid.add(card);
        });
        add(grid);

        Div info=new Div(); info.addClassName("section-card");
        info.add(new H3("Demo assurance workflow"));
        info.add(new Paragraph(
            "Data ingestion → quality checks → rules/statistics/ML → explainable risk alert → "
            + "human investigation → evidence → finding → management action → report."
        ));
        add(info);
    }
}
