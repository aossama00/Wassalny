package com.wassalny.transport;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransportModeRepository extends JpaRepository<TransportMode, Long> {
    List<TransportMode> findByActiveOrderByIdAsc(Integer active);
}
