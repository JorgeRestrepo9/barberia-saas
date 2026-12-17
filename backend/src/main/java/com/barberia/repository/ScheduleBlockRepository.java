package com.barberia.repository;

import com.barberia.domain.ScheduleBlock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface ScheduleBlockRepository extends JpaRepository<ScheduleBlock, Long> {

    List<ScheduleBlock> findByBarberIdAndStartAtLessThanAndEndAtGreaterThan(
            Long barberId,
            Instant rangeEnd,
            Instant rangeStart
    );

    List<ScheduleBlock> findByBarberIdAndStartAtBetweenOrderByStartAtAsc(
            Long barberId,
            Instant rangeStart,
            Instant rangeEnd
    );
}
