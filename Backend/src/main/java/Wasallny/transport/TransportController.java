package Wasallny.transport;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static Wasallny.transport.TransportDtos.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Transport", description = "Transport modes, routes and stops in Egypt")
public class TransportController {
    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @GetMapping("/health")
    @Operation(summary = "Lightweight liveness check")
    public HealthResponse health() {
        return new HealthResponse("UP", "wassalny-api");
    }

    @GetMapping("/transport/modes")
    @Operation(summary = "List active transport modes", description = "e.g. Metro, Bus, Microbus, Tram")
    public List<ModeResponse> getModes() {
        return transportService.getActiveModes();
    }

    @GetMapping("/transport/routes")
    @Operation(summary = "List active routes, optionally filtered by mode")
    @ApiResponse(responseCode = "200", description = "Routes found")
    @ApiResponse(responseCode = "404", description = "Transport mode not found")
    public List<RouteResponse> getRoutes(
            @Parameter(description = "Filter by transport mode id") @RequestParam(required = false) Long modeId) {
        return transportService.getActiveRoutes(modeId);
    }

    @GetMapping("/transport/stops")
    @Operation(summary = "List active stops / stations with coordinates")
    public List<StopResponse> getStops() {
        return transportService.getActiveStops();
    }

    public record HealthResponse(String status, String service) {}
}
