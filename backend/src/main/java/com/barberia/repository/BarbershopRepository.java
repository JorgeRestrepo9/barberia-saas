package com.barberia.repository;

import com.barberia.domain.Barbershop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BarbershopRepository extends JpaRepository<Barbershop, Long> {

    Optional<Barbershop> findBySlug(String slug);

    Optional<Barbershop> findFirstByActiveTrueOrderByIdAsc();
}
