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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "schedule_blocks")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduleBlock extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barbershop_id", nullable = false)
    private Barbershop barbershop;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barber_id", nullable = false)
    private Barber barber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "block_type", nullable = false, length = 20)
    private BlockType type;

    @Size(max = 255)
    @Column(length = 255)
    private String reason;

    @NotNull
    @Column(name = "start_at", nullable = false)
    private Instant startAt;

    @NotNull
    @Column(name = "end_at", nullable = false)
    private Instant endAt;

    public ScheduleBlock(Barbershop barbershop,
                         Barber barber,
                         BlockType type,
                         String reason,
                         Instant startAt,
                         Instant endAt) {
        if (!endAt.isAfter(startAt)) {
            throw new IllegalArgumentException("El bloqueo debe terminar después de su hora de inicio.");
        }
        this.barbershop = barbershop;
        this.barber = barber;
        this.type = type;
        this.reason = reason;
        this.startAt = startAt;
        this.endAt = endAt;
    }
}
