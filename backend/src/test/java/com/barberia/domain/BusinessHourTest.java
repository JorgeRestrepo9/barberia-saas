package com.barberia.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessHourTest {

    private final Barbershop barbershop = new Barbershop(
            "Barbería Ónix",
            "barberia-onix",
            "Barbería premium de demostración.",
            "Av. Reforma 128",
            "+52 55 1234 5678",
            "hola@barberiaonix.demo",
            "America/Mexico_City"
    );

    private final Barber barber = new Barber(
            barbershop,
            "Mateo Rivas",
            "mateo-rivas",
            "Especialista en fades.",
            "/images/barbers/mateo-rivas.jpg"
    );

    @Test
    void shouldRejectEndTimeBeforeStartTime() {
        assertThatThrownBy(() -> new BusinessHour(
                barber,
                DayOfWeek.MONDAY,
                LocalTime.of(18, 0),
                LocalTime.of(10, 0)
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldCreateActiveBusinessHour() {
        BusinessHour businessHour = new BusinessHour(
                barber,
                DayOfWeek.MONDAY,
                LocalTime.of(10, 0),
                LocalTime.of(19, 0)
        );

        assertThat(businessHour.isActive()).isTrue();
        assertThat(businessHour.getDayOfWeek()).isEqualTo(DayOfWeek.MONDAY);
    }

    @Test
    void shouldCreateServiceWithPositiveDurationAndPrice() {
        SalonService service = new SalonService(
                barbershop,
                "Corte Clásico",
                "Corte personalizado.",
                30,
                new BigDecimal("15.00")
        );

        assertThat(service.getDurationMinutes()).isEqualTo(30);
        assertThat(service.getPrice()).isEqualByComparingTo(new BigDecimal("15.00"));
    }
}
