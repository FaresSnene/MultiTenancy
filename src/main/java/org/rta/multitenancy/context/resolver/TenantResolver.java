package org.rta.multitenancy.context.resolver;

public interface TenantResolver<T> {

    String resolveTenantId(T object);
}
