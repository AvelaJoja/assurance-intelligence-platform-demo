package com.assurance.platform.ui;

import jakarta.annotation.security.RolesAllowed;

import com.assurance.platform.security.Role;
import com.assurance.platform.service.PlatformService;
import com.assurance.platform.user.AppUser;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.*;

@Route(value="users", layout=MainLayout.class)
@RolesAllowed({"OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN"})
@PageTitle("Users | Assurance Intelligence")
public class UsersView extends VerticalLayout {
    public UsersView(PlatformService service) {
        setPadding(true);
        add(header("Users & Access","Enterprise identities and role assignments."));
        Grid<AppUser> grid=new Grid<>(AppUser.class,false);
        grid.addColumn(u->u.getFirstName()+" "+u.getLastName()).setHeader("Name");
        grid.addColumn(AppUser::getEmail).setHeader("Email");
        grid.addColumn(u->u.getRole().name()).setHeader("Role");
        grid.addColumn(u->u.getOrganization().getCode()).setHeader("Organization");
        grid.addColumn(u->u.isMfaEnabled()?"Enabled":"Ready for MFA").setHeader("MFA");
        grid.addColumn(u->u.isActive()?"Active":"Disabled").setHeader("Status");
        grid.setItems(service.users.findAllByOrganizationId(service.demoOrg().getId()));
        grid.setHeight("560px");
        add(grid);
    }
    private Div header(String t,String s){
        Div d=new Div(); d.addClassName("premium-header");
        H2 h=new H2(t); h.addClassName("premium-title"); Paragraph p=new Paragraph(s); p.addClassName("premium-subtitle");
        d.add(h,p); return d;
    }
}
