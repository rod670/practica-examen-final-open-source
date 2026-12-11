package com.apuwinery.platform.u202311464.Winery.Interfaces.REST;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Queries.GetAllWineBatchQuery;
import com.apuwinery.platform.u202311464.Winery.Domain.Services.WineBatchQueryServices;
import com.apuwinery.platform.u202311464.Winery.Interfaces.REST.Resources.WineBatchResource;
import com.apuwinery.platform.u202311464.Winery.Interfaces.REST.Transform.WineBatchResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/wine-batches", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Batches", description = "Wine batch monitoring endpoints")
@RequiredArgsConstructor
public class WineBatchesController {

    private final WineBatchQueryServices queryService;

    @GetMapping
    @Operation(summary = "Get all wine batches")
    public ResponseEntity<List<WineBatchResource>> getAllWineBatches() {
        var batches = queryService.handle(new GetAllWineBatchQuery());
        var resources = batches.stream()
                .map(WineBatchResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}