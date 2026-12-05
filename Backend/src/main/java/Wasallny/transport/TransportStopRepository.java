package com.wassalny.transport;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransportStopRepository extends JpaRepository<TransportStop, Long> {
    List<TransportStop> findByActiveOrderByNameEnAsc(Integer active);
}
