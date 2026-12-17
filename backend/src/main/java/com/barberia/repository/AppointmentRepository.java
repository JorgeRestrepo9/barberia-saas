package com.barberia.repository;

import com.barberia.domain.Appointment;
import com.barberia.domain.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    Optional<Appointment> findByPublicCode(String publicCode);

    List<Appointment> findByBarberIdAndStartAtBetweenOrderByStartAtAsc(
            Long barberId,
            Instant rangeStart,
            Instant rangeEnd
    );

    List<Appointment> findByBarbershopIdAndStartAtBetweenOrderByStartAtAsc(
            Long barbershopId,
            Instant rangeStart,
            Instant rangeEnd
    );

    boolean existsByBarberIdAndStatusNotAndStartAtLessThanAndEndAtGreaterThan(
            Long barberId,
            AppointmentStatus excludedStatus,
            Instant candidateEndAt,
            Instant candidateStartAt
    );
}
