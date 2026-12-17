package com.barberia.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "appointments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Appointment extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Pattern(regexp = "^[A-Z0-9]{8,16}$")
    @Column(name = "public_code", nullable = false, length = 32, unique = true)
    private String publicCode;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barbershop_id", nullable = false)
    private Barbershop barbershop;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barber_id", nullable = false)
    private Barber barber;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private SalonService service;

    @NotBlank
    @Size(max = 120)
    @Column(name = "customer_name", nullable = false, length = 120)
    private String customerName;

    @Size(max = 40)
    @Column(name = "customer_phone", length = 40)
    private String customerPhone;

    @Email
    @Size(max = 180)
    @Column(name = "customer_email", length = 180)
    private String customerEmail;

    @NotNull
    @Column(name = "start_at", nullable = false)
    private Instant startAt;

    @NotNull
    @Column(name = "end_at", nullable = false)
    private Instant endAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AppointmentStatus status = AppointmentStatus.PENDING;

    @Version
    @Column(nullable = false)
    private Integer version = 0;

    public Appointment(String publicCode,
                       Barbershop barbershop,
                       Barber barber,
                       SalonService service,
                       String customerName,
                       String customerPhone,
                       String customerEmail,
                       Instant startAt,
                       Instant endAt) {
        if (!endAt.isAfter(startAt)) {
            throw new IllegalArgumentException("La cita debe terminar después de su hora de inicio.");
        }
        if (isBlank(customerPhone) && isBlank(customerEmail)) {
            throw new IllegalArgumentException("Debes proporcionar un teléfono o un email de contacto.");
        }

        this.publicCode = publicCode;
        this.barbershop = barbershop;
        this.barber = barber;
        this.service = service;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerEmail = customerEmail;
        this.startAt = startAt;
        this.endAt = endAt;
        this.status = AppointmentStatus.PENDING;
        this.version = 0;
    }

    public void complete() {
        if (status == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException("Una cita cancelada no puede completarse.");
        }
        status = AppointmentStatus.COMPLETED;
    }

    public void cancel() {
        if (status == AppointmentStatus.COMPLETED) {
            throw new IllegalStateException("Una cita completada no puede cancelarse.");
        }
        if (status == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException("La cita ya está cancelada.");
        }
        status = AppointmentStatus.CANCELLED;
    }

    public boolean isCancelled() {
        return status == AppointmentStatus.CANCELLED;
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
