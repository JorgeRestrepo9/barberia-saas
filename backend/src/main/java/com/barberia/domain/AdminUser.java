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
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "admin_users")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AdminUser extends BaseAuditableEntity {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String username;

    @Email
    @Size(max = 180)
    @Column(length = 180)
    private String email;

    @NotBlank
    @Size(max = 100)
    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @NotBlank
    @Size(max = 120)
    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barber_id")
    private Barber barber;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false)
    private boolean demo = false;

    @Column(name = "last_login_at")
    private Instant lastLoginAt;

    public AdminUser(String username,
                     String email,
                     String passwordHash,
                     String fullName,
                     UserRole role,
                     Barber barber,
                     boolean demo) {
        if (role == UserRole.BARBER && barber == null) {
            throw new IllegalArgumentException("Un usuario con rol BARBER debe estar asociado a un barbero.");
        }
        if (role == UserRole.ADMIN && barber != null) {
            throw new IllegalArgumentException("Un usuario con rol ADMIN no debe estar asociado a un barbero.");
        }

        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.role = role;
        this.barber = barber;
        this.active = true;
        this.demo = demo;
    }

    public void recordLogin(Instant loginAt) {
        this.lastLoginAt = loginAt;
    }
}
