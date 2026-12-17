package com.barberia.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AppointmentTest {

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

    private final SalonService service = new SalonService(
            barbershop,
            "Fade Premium",
            "Degradado de precisión.",
            45,
            new BigDecimal("24.00")
    );

    @Test
    void shouldRejectAppointmentThatEndsBeforeItStarts() {
        Instant start = Instant.parse("2026-12-20T16:00:00Z");
        Instant end = start.minus(45, ChronoUnit.MINUTES);

        assertThatThrownBy(() -> new Appointment(
                "BK7Q4M2RZ",
                barbershop,
                barber,
                service,
                "Cliente Demo",
                "+525512345678",
                null,
                start,
                end
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRequireAtLeastOneContactChannel() {
        Instant start = Instant.parse("2026-12-20T16:00:00Z");
        Instant end = start.plus(45, ChronoUnit.MINUTES);

        assertThatThrownBy(() -> new Appointment(
                "BK7Q4M2RZ",
                barbershop,
                barber,
                service,
                "Cliente Demo",
                null,
                null,
                start,
                end
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldMovePendingAppointmentToCompleted() {
        Appointment appointment = createValidAppointment();

        appointment.complete();

        assertThat(appointment.getStatus()).isEqualTo(AppointmentStatus.COMPLETED);
    }

    @Test
    void shouldRejectCancellingCompletedAppointment() {
        Appointment appointment = createValidAppointment();
        appointment.complete();

        assertThatThrownBy(appointment::cancel).isInstanceOf(IllegalStateException.class);
    }

    private Appointment createValidAppointment() {
        Instant start = Instant.parse("2026-12-20T16:00:00Z");
        Instant end = start.plus(45, ChronoUnit.MINUTES);

        return new Appointment(
                "BK7Q4M2RZ",
                barbershop,
                barber,
                service,
                "Cliente Demo",
                "+525512345678",
                "cliente@example.com",
                start,
                end
        );
    }
}
