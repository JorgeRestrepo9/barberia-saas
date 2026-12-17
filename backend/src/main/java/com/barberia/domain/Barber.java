package com.barberia.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "barbers", uniqueConstraints = {
        @UniqueConstraint(name = "uq_barbers_slug", columnNames = "slug")
})
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Barber extends BaseAuditableEntity {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barbershop_id", nullable = false)
    private Barbershop barbershop;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String name;

    @NotBlank
    @Size(max = 140)
    @Column(nullable = false, length = 140)
    private String slug;

    @Column(columnDefinition = "text")
    private String bio;

    @Size(max = 500)
    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(nullable = false)
    private boolean active = true;

    @Version
    @Setter(AccessLevel.NONE)
    @Column(nullable = false)
    private Integer version = 0;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "barber_specialties",
            joinColumns = @JoinColumn(name = "barber_id"),
            inverseJoinColumns = @JoinColumn(name = "specialty_id")
    )
    @OrderBy("name")
    private Set<Specialty> specialties = new LinkedHashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "barber_services",
            joinColumns = @JoinColumn(name = "barber_id"),
            inverseJoinColumns = @JoinColumn(name = "service_id")
    )
    @OrderBy("name")
    private Set<SalonService> services = new LinkedHashSet<>();

    public Barber(Barbershop barbershop,
                  String name,
                  String slug,
                  String bio,
                  String photoUrl) {
        this.barbershop = barbershop;
        this.name = name;
        this.slug = slug;
        this.bio = bio;
        this.photoUrl = photoUrl;
        this.active = true;
        this.version = 0;
    }

    public void addSpecialty(Specialty specialty) {
        specialties.add(specialty);
    }

    public void removeSpecialty(Specialty specialty) {
        specialties.remove(specialty);
    }

    public void addService(SalonService service) {
        services.add(service);
    }

    public void removeService(SalonService service) {
        services.remove(service);
    }
}
