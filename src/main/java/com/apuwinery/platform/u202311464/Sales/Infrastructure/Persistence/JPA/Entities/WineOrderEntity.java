package com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Entities;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.ValueObjects.OrderPriority;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "wine_orders")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
public class WineOrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String orderCode;

    @Column(nullable = false)
    private Long wineBatchId;

    @Column(nullable = false)
    private Integer bottleCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderPriority orderPriority;

    @Column(nullable = false)
    private LocalDateTime orderedAt;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private Instant updatedAt;
}