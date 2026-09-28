package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.security.*;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

import java.util.Arrays;
import java.util.stream.Collectors;

@Route(value="roles", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN"})
@PageTitle("Roles & Permissions | Assurance Intelligence")
public class RolesView extends VerticalLayout {
    public RolesView() {
        setPadding(true);
        add(header("Roles & Permissions","Fine-grained access controls for assurance operations."));
        Grid<Role> grid=new Grid<>();
        grid.addColumn(Role::name).setHeader("Role");
        grid.addColumn(r -> RolePermissions.forRole(r).stream().map(Enum::name).collect(Collectors.joining(", ")))
            .setHeader("Permissions");
        grid.setItems(Arrays.asList(Role.values()));
        grid.setHeight("600px");
        add(grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
