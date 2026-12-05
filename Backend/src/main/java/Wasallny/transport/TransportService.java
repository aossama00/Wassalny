package Wasallny.transport;

import java.util.List;

import static Wasallny.transport.TransportDtos.*;

/**
 * Business operations for transport reference data (modes, routes, stops).
 * Controllers depend on this interface, never on repositories directly.
 */
public interface TransportService {
    List<ModeResponse> getActiveModes();

    /** @param modeId optional filter; when null all active routes are returned. */
    List<RouteResponse> getActiveRoutes(Long modeId);

    List<StopResponse> getActiveStops();
}
