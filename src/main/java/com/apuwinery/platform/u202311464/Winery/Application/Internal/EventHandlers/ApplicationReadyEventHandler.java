package com.apuwinery.platform.u202311464.Winery.Application.Internal.EventHandlers;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202311464.Winery.Domain.Repositories.WineBatchRepository;
import com.apuwinery.platform.u202311464.Winery.Domain.Services.WineBatchCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final WineBatchRepository repository;
    private final WineBatchCommandService commandService;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        if (repository.count() > 0) return;

        commandService.handle(new CreateWineBatchCommand("APU-BATCH-00011", 350, 3.50, 4.25));
        commandService.handle(new CreateWineBatchCommand("APU-BATCH-00032", 120, 3.60, 4.80));
        commandService.handle(new CreateWineBatchCommand("APU-BATCH-00064", 800, 3.82, 5.10));
        commandService.handle(new CreateWineBatchCommand("APU-BATCH-00128", 450, 3.45, 3.15));
    }
}
