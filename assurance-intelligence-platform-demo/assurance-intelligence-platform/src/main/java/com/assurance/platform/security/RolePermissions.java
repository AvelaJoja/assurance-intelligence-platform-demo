package com.assurance.platform.security;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class RolePermissions {
    private RolePermissions() {}

    private static Set<Permission> set(Permission... p) {
        return EnumSet.of(p[0], p);
    }

    private static final Map<Role, Set<Permission>> MAP = Map.of(
        Role.OWNER, EnumSet.allOf(Permission.class),
        Role.PLATFORM_ADMIN, set(
            Permission.PLATFORM_VIEW, Permission.PLATFORM_CONFIGURE, Permission.USER_VIEW,
            Permission.USER_CREATE, Permission.USER_UPDATE, Permission.USER_DISABLE,
            Permission.ROLE_VIEW, Permission.ROLE_ASSIGN, Permission.DATA_VIEW,
            Permission.ANALYTICS_VIEW, Permission.RISK_VIEW, Permission.INVESTIGATION_VIEW,
            Permission.REPORT_VIEW, Permission.AUDIT_LOG_VIEW, Permission.SECURITY_VIEW
        ),
        Role.ASSURANCE_ADMIN, set(
            Permission.DATA_VIEW, Permission.DATA_IMPORT, Permission.ANALYTICS_VIEW,
            Permission.ANALYTICS_RUN, Permission.ANALYTICS_CONFIGURE, Permission.RISK_VIEW,
            Permission.RISK_CREATE, Permission.RISK_ASSIGN, Permission.INVESTIGATION_VIEW,
            Permission.INVESTIGATION_CREATE, Permission.INVESTIGATION_UPDATE,
            Permission.EVIDENCE_VIEW, Permission.EVIDENCE_UPLOAD, Permission.FINDING_VIEW,
            Permission.FINDING_CREATE, Permission.FINDING_UPDATE, Permission.REPORT_VIEW,
            Permission.REPORT_CREATE
        ),
        Role.AUDIT_MANAGER, set(
            Permission.DATA_VIEW, Permission.ANALYTICS_VIEW, Permission.ANALYTICS_RUN,
            Permission.RISK_VIEW, Permission.RISK_ASSIGN, Permission.INVESTIGATION_VIEW,
            Permission.INVESTIGATION_CREATE, Permission.INVESTIGATION_UPDATE,
            Permission.INVESTIGATION_CLOSE, Permission.EVIDENCE_VIEW,
            Permission.EVIDENCE_UPLOAD, Permission.FINDING_VIEW, Permission.FINDING_CREATE,
            Permission.FINDING_UPDATE, Permission.FINDING_CLOSE, Permission.REPORT_VIEW,
            Permission.REPORT_CREATE, Permission.REPORT_EXPORT
        ),
        Role.AUDITOR, set(
            Permission.DATA_VIEW, Permission.ANALYTICS_VIEW, Permission.ANALYTICS_RUN,
            Permission.RISK_VIEW, Permission.INVESTIGATION_VIEW, Permission.INVESTIGATION_CREATE,
            Permission.INVESTIGATION_UPDATE, Permission.EVIDENCE_VIEW,
            Permission.EVIDENCE_UPLOAD, Permission.FINDING_VIEW, Permission.FINDING_CREATE,
            Permission.REPORT_VIEW, Permission.REPORT_CREATE
        ),
        Role.INVESTIGATOR, set(
            Permission.DATA_VIEW, Permission.RISK_VIEW, Permission.INVESTIGATION_VIEW,
            Permission.INVESTIGATION_CREATE, Permission.INVESTIGATION_UPDATE,
            Permission.INVESTIGATION_CLOSE, Permission.EVIDENCE_VIEW,
            Permission.EVIDENCE_UPLOAD, Permission.FINDING_VIEW, Permission.REPORT_VIEW
        ),
        Role.MANAGEMENT, set(
            Permission.DATA_VIEW, Permission.RISK_VIEW, Permission.INVESTIGATION_VIEW,
            Permission.FINDING_VIEW, Permission.REPORT_VIEW, Permission.REPORT_EXPORT
        ),
        Role.DATA_ENGINEER, set(
            Permission.DATA_VIEW, Permission.DATA_IMPORT, Permission.DATA_EXPORT,
            Permission.ANALYTICS_VIEW, Permission.ANALYTICS_RUN
        ),
        Role.SECURITY_ADMIN, set(
            Permission.PLATFORM_VIEW, Permission.USER_VIEW, Permission.USER_CREATE,
            Permission.USER_UPDATE, Permission.USER_DISABLE, Permission.ROLE_VIEW,
            Permission.ROLE_ASSIGN, Permission.AUDIT_LOG_VIEW, Permission.SECURITY_VIEW,
            Permission.SECURITY_CONFIGURE
        ),
        Role.READ_ONLY, set(
            Permission.DATA_VIEW, Permission.ANALYTICS_VIEW, Permission.RISK_VIEW,
            Permission.INVESTIGATION_VIEW, Permission.EVIDENCE_VIEW,
            Permission.FINDING_VIEW, Permission.REPORT_VIEW
        )
    );

    public static Set<Permission> forRole(Role role) {
        return MAP.getOrDefault(role, Set.of());
    }

    public static boolean has(Role role, Permission permission) {
        return forRole(role).contains(permission);
    }
}
