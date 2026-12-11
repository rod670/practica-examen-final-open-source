package com.apuwinery.platform.u202311464.Shared.Domain.Model.aggregates;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.AbstractAggregateRoot;
import java.time.Instant;

@Getter
@Setter
public abstract class AuditableAbstractAggregateRoot<T extends AuditableAbstractAggregateRoot<T>>
        extends AbstractAggregateRoot<T> {
    private Long id;
    private Instant createdAt;
    private Instant updatedAt;
}