package com.apuwinery.platform.u202311464.Sales.Interfaces.REST;

import com.apuwinery.platform.u202311464.Sales.Domain.Services.WineOrderCommandService;
import com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Resources.CreateWineOrderResource;
import com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Transform.CreateWineOrderCommandFromResourceAssembler;
import com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Transform.WineOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(value = "/api/v1/wine-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Orders", description = "Wine order allocation endpoints")
@RequiredArgsConstructor
public class WineOrdersController {

    private final WineOrderCommandService commandService;

    @PostMapping
    @Operation(summary = "Create a new wine order")
    public ResponseEntity<?> createWineOrder(@RequestBody CreateWineOrderResource resource) {
        var command = CreateWineOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = commandService.handle(command);

        if (!result.isSuccess()) {
            HttpStatus status = switch (result.getErrorCode()) {
                case "NOT_FOUND" -> HttpStatus.NOT_FOUND;
                case "CONFLICT" -> HttpStatus.CONFLICT;
                default -> HttpStatus.BAD_REQUEST;
            };
            return ResponseEntity.status(status).body(Map.of(
                    "error", result.getErrorCode(),
                    "message", result.getMessage()
            ));
        }

        var orderResource = WineOrderResourceFromEntityAssembler.toResourceFromEntity(result.getData());
        return ResponseEntity.status(HttpStatus.CREATED).body(orderResource);
    }
}