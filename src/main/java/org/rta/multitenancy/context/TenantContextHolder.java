package org.rta.multitenancy.context;

public final class TenantContextHolder {
    private final static ThreadLocal<String> tenant = new ThreadLocal<>();

    public static void setCurrentTenant(String tenantId) {
        tenant.set(tenantId);
    }
    public static String getCurrentTenant() {
        return tenant.get();
    }
    public static void clearCurrentTenant() {
        tenant.remove();
    }
}
