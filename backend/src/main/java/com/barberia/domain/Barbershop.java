package com.barberia.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "barbershops")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Barbershop extends BaseAuditableEntity {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String name;

    @NotBlank
    @Size(max = 140)
    @Column(nullable = false, length = 140, unique = true)
    private String slug;

    @Column(columnDefinition = "text")
    private String description;

    @Size(max = 255)
    @Column(length = 255)
    private String address;

    @Size(max = 40)
    @Column(length = 40)
    private String phone;

    @Email
    @Size(max = 180)
    @Column(length = 180)
    private String email;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String timezone;

    @Column(nullable = false)
    private boolean active = true;

    public Barbershop(String name,
                      String slug,
                      String description,
                      String address,
                      String phone,
                      String email,
                      String timezone) {
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.timezone = timezone;
        this.active = true;
    }
}
