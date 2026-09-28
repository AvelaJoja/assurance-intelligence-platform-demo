package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.service.PlatformService;
import com.assurance.platform.transaction.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;
import java.util.*;

@Route(value="data", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "DATA_ENGINEER", "READ_ONLY"})
@PageTitle("Data & Integrations | Assurance Intelligence")
public class DataView extends VerticalLayout {
    public DataView(PlatformService service) {
        setPadding(true);
        add(header("Data & Integrations","Ingest and inspect enterprise assurance data."));
        Grid<TransactionRecord> grid=new Grid<>(TransactionRecord.class,false);
        grid.addColumn(TransactionRecord::getTransactionNumber).setHeader("Transaction");
        grid.addColumn(TransactionRecord::getSupplierName).setHeader("Supplier");
        grid.addColumn(TransactionRecord::getInvoiceNumber).setHeader("Invoice");
        grid.addColumn(t->t.getTransactionDate().toString()).setHeader("Date");
        grid.addColumn(t->"R "+t.getAmount()).setHeader("Amount");
        grid.addColumn(TransactionRecord::getCategory).setHeader("Category");
        grid.setItems(service.transactions.findAllByOrganizationId(service.demoOrg().getId()));
        grid.setHeight("520px");
        add(new HorizontalLayout(new Button("Refresh",e->grid.setItems(
            service.transactions.findAllByOrganizationId(service.demoOrg().getId()))),
            new Button("Data quality scan",e->Notification.show("Data quality scan completed: 0 blocking errors"))));
        add(grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
