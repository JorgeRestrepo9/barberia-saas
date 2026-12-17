package com.barberia.repository;

import com.barberia.domain.SalonService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SalonServiceRepository extends JpaRepository<SalonService, Long> {

    List<SalonService> findByBarbershopIdAndActiveTrueOrderByName(Long barbershopId);

    Optional<SalonService> findByIdAndBarbershopId(Long id, Long barbershopId);

    boolean existsByBarbershopIdAndNameIgnoreCase(Long barbershopId, String name);
}
