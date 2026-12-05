package com.wassalny.transport;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import static com.wassalny.transport.TransportDtos.*;

@RestController
@RequestMapping("/api/v1")
public class TransportController {
    private final TransportModeRepository modeRepository;
    private final TransportRouteRepository routeRepository;
    private final TransportStopRepository stopRepository;

    public TransportController(TransportModeRepository modeRepository,
                               TransportRouteRepository routeRepository,
                               TransportStopRepository stopRepository) {
        this.modeRepository = modeRepository;
        this.routeRepository = routeRepository;
        this.stopRepository = stopRepository;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("UP", "wassalny-api");
    }

    @GetMapping("/transport/modes")
    public List<ModeResponse> getModes() {
        return modeRepository.findByActiveOrderByIdAsc(1).stream()
                .map(TransportDtos::from)
                .toList();
    }

    @GetMapping("/transport/routes")
    public List<RouteResponse> getRoutes(@RequestParam(required = false) Long modeId) {
        var routes = modeId == null
                ? routeRepository.findByActiveOrderByNameEnAsc(1)
                : routeRepository.findByMode_IdAndActiveOrderByNameEnAsc(modeId, 1);

        return routes.stream().map(TransportDtos::from).toList();
    }

    @GetMapping("/transport/stops")
    public List<StopResponse> getStops() {
        return stopRepository.findByActiveOrderByNameEnAsc(1).stream()
                .map(TransportDtos::from)
                .toList();
    }

    public record HealthResponse(String status, String service) {}
}
