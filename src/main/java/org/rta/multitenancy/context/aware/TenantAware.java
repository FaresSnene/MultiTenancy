package org.rta.multitenancy.context.aware;

import org.rta.multitenancy.context.TenantContextHolder;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TenantAware implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(TenantContextHolder.getCurrentTenant());
    }
}
