package Wasallny.transport;

import Wasallny.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static Wasallny.transport.TransportDtos.*;

/** Read-only transaction keeps lazy relations loadable while mapping entities to DTOs. */
@Service
@Transactional(readOnly = true)
public class TransportServiceImpl implements TransportService {
    private static final int ACTIVE = 1;

    private final TransportModeRepository modeRepository;
    private final TransportRouteRepository routeRepository;
    private final TransportStopRepository stopRepository;

    public TransportServiceImpl(TransportModeRepository modeRepository,
                                TransportRouteRepository routeRepository,
                                TransportStopRepository stopRepository) {
        this.modeRepository = modeRepository;
        this.routeRepository = routeRepository;
        this.stopRepository = stopRepository;
    }

    @Override
    public List<ModeResponse> getActiveModes() {
        return modeRepository.findByActiveOrderByIdAsc(ACTIVE).stream()
                .map(TransportDtos::from)
                .toList();
    }

    @Override
    public List<RouteResponse> getActiveRoutes(Long modeId) {
        if (modeId == null) {
            return routeRepository.findByActiveOrderByNameEnAsc(ACTIVE).stream()
                    .map(TransportDtos::from)
                    .toList();
        }
        if (!modeRepository.existsById(modeId)) {
            throw new ResourceNotFoundException("Transport mode " + modeId + " not found");
        }
        return routeRepository.findByMode_IdAndActiveOrderByNameEnAsc(modeId, ACTIVE).stream()
                .map(TransportDtos::from)
                .toList();
    }

    @Override
    public List<StopResponse> getActiveStops() {
        return stopRepository.findByActiveOrderByNameEnAsc(ACTIVE).stream()
                .map(TransportDtos::from)
                .toList();
    }
}
