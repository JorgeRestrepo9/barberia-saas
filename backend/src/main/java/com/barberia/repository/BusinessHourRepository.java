package com.barberia.repository;

import com.barberia.domain.BusinessHour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

public interface BusinessHourRepository extends JpaRepository<BusinessHour, Long> {

    List<BusinessHour> findByBarberIdAndActiveTrue(Long barberId);

    Optional<BusinessHour> findByBarberIdAndDayOfWeekAndActiveTrue(Long barberId, DayOfWeek dayOfWeek);

    boolean existsByBarberIdAndDayOfWeek(Long barberId, DayOfWeek dayOfWeek);
}
