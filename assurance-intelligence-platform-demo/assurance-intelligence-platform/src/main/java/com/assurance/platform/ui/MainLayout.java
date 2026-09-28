package com.assurance.platform.ui;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class MainLayout extends AppLayout {
    public MainLayout() {
        Div brand = new Div();
        brand.addClassName("brand");
        brand.setText("ASSURANCE INTELLIGENCE");
        addToDrawer(brand);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Set<String> authorities = auth == null ? Set.of() : auth.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toSet());

        SideNav nav = new SideNav();
        item(nav, "Dashboard", "/", authorities);
        item(nav, "Data & Integrations", "/data", authorities, "OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "DATA_ENGINEER", "READ_ONLY");
        item(nav, "Analytics", "/analytics", authorities, "OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "DATA_ENGINEER");
        item(nav, "Risk Intelligence", "/risks", authorities, "OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY");
        item(nav, "Investigations", "/investigations", authorities, "OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY");
        item(nav, "Evidence", "/evidence", authorities, "OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY");
        item(nav, "Findings", "/findings", authorities, "OWNER", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY");
        item(nav, "Reports", "/reports", authorities, "OWNER", "PLATFORM_ADMIN", "ASSURANCE_ADMIN", "AUDIT_MANAGER", "AUDITOR", "INVESTIGATOR", "MANAGEMENT", "READ_ONLY");
        item(nav, "Users", "/users", authorities, "OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN");
        item(nav, "Roles & Permissions", "/roles", authorities, "OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN");
        item(nav, "Audit Trail", "/audit", authorities, "OWNER", "PLATFORM_ADMIN", "SECURITY_ADMIN", "AUDIT_MANAGER");
        addToDrawer(nav);

        H2 header = new H2("Assurance Intelligence Platform");
        header.getStyle().set("margin", "0").set("font-size", "18px");
        addToNavbar(header);
    }

    private void item(SideNav nav, String label, String path, Set<String> authorities, String... roles) {
        if (roles.length == 0 || Arrays.stream(roles).anyMatch(r -> authorities.contains("ROLE_" + r))) {
            nav.addItem(new SideNavItem(label, path));
        }
    }
}
