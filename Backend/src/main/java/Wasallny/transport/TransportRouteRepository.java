package com.wassalny.transport;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransportRouteRepository extends JpaRepository<TransportRoute, Long> {
    @EntityGraph(attributePaths = {"mode", "operator"})
    List<TransportRoute> findByActiveOrderByNameEnAsc(Integer active);

    @EntityGraph(attributePaths = {"mode", "operator"})
    List<TransportRoute> findByMode_IdAndActiveOrderByNameEnAsc(Long modeId, Integer active);
}
