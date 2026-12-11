package com.apuwinery.platform.u202311464.Winery.Infrastructure.Persistence.JPA.repositories;

import com.apuwinery.platform.u202311464.Winery.Infrastructure.Persistence.JPA.entities.WineBatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaWineBatchRepository extends JpaRepository<WineBatchEntity, Long> {
    boolean existsByBatchCode(String batchCode);
}