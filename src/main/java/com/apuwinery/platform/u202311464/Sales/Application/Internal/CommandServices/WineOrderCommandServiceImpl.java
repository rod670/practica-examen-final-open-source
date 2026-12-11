package com.apuwinery.platform.u202311464.Sales.Application.Internal.CommandServices;

import com.apuwinery.platform.u202311464.Sales.Application.Internal.OutboundServices.ACL.ExternalWineryService;
import com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates.WineOrder;
import com.apuwinery.platform.u202311464.Sales.Domain.Model.Commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202311464.Sales.Domain.Repositories.WineOrderRepository;
import com.apuwinery.platform.u202311464.Sales.Domain.Services.WineOrderCommandService;
import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Result;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Events.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WineOrderCommandServiceImpl implements WineOrderCommandService {

    private final WineOrderRepository repository;
    private final ExternalWineryService externalWineryService;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public Result<WineOrder> handle(CreateWineOrderCommand command) {
        if (repository.existsByOrderCode(command.orderCode())) {
            return Result.failure("CONFLICT", "Order code already exists: " + command.orderCode());
        }
        if (!externalWineryService.existsBatchById(command.wineBatchId())) {
            return Result.failure("NOT_FOUND", "Wine batch not found with ID: " + command.wineBatchId());
        }
        if (!externalWineryService.isBatchReadyForBottling(command.wineBatchId())) {
            return Result.failure("BAD_REQUEST", "Wine batch is currently FERMENTING and not ready for bottling.");
        }

        try {
            WineOrder order = new WineOrder(
                    command.orderCode(),
                    command.wineBatchId(),
                    command.bottleCount(),
                    command.orderPriority(),
                    command.orderedAt()
            );
            WineOrder savedOrder = repository.save(order);

            eventPublisher.publishEvent(new OrderPlacedEvent(
                    savedOrder.getWineBatchId(),
                    savedOrder.getId(),
                    savedOrder.getOrderPriority().name(),
                    savedOrder.getOrderedAt()
            ));

            return Result.success(savedOrder);
        } catch (IllegalArgumentException e) {
            return Result.failure("BAD_REQUEST", e.getMessage());
        }
    }
}