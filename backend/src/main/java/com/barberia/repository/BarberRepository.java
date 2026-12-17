package com.barberia.repository;

import com.barberia.domain.Barber;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BarberRepository extends JpaRepository<Barber, Long> {

    @EntityGraph(attributePaths = {"specialties", "services"})
    List<Barber> findByBarbershopIdAndActiveTrueOrderByName(Long barbershopId);

    @EntityGraph(attributePaths = {"specialties", "services"})
    Optional<Barber> findByIdAndBarbershopId(Long id, Long barbershopId);

    Optional<Barber> findBySlug(String slug);

    boolean existsBySlug(String slug);
}
