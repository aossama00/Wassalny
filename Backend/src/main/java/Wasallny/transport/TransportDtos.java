package com.wassalny.transport;

import java.math.BigDecimal;

public final class TransportDtos {
    private TransportDtos() {}

    public record ModeResponse(Long id, String code, String nameEn, String nameAr, boolean active) {}
    public record RouteResponse(Long id, String code, String nameEn, String nameAr,
                                Long modeId, String modeCode, String modeNameEn,
                                Long operatorId, String operatorNameEn, boolean active) {}
    public record StopResponse(Long id, String code, String nameEn, String nameAr,
                               BigDecimal latitude, BigDecimal longitude, boolean active) {}

    static ModeResponse from(TransportMode mode) {
        return new ModeResponse(mode.getId(), mode.getCode(), mode.getNameEn(), mode.getNameAr(), mode.isActive());
    }

    static RouteResponse from(TransportRoute route) {
        var mode = route.getMode();
        var operator = route.getOperator();
        return new RouteResponse(route.getId(), route.getCode(), route.getNameEn(), route.getNameAr(),
                mode.getId(), mode.getCode(), mode.getNameEn(),
                operator == null ? null : operator.getId(),
                operator == null ? null : operator.getNameEn(), route.isActive());
    }

    static StopResponse from(TransportStop stop) {
        return new StopResponse(stop.getId(), stop.getCode(), stop.getNameEn(), stop.getNameAr(),
                stop.getLatitude(), stop.getLongitude(), stop.isActive());
    }
}
