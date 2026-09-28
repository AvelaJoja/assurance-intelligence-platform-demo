package com.assurance.platform;

import com.assurance.platform.security.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RolePermissionsTest {
    @Test void ownerHasAllPermissions() {
        assertEquals(Permission.values().length, RolePermissions.forRole(Role.OWNER).size());
    }
    @Test void readonlyCannotCreateFindings() {
        assertFalse(RolePermissions.has(Role.READ_ONLY, Permission.FINDING_CREATE));
    }
    @Test void auditorCanInvestigate() {
        assertTrue(RolePermissions.has(Role.AUDITOR, Permission.INVESTIGATION_CREATE));
    }
}
