package ada.project.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
public class Vehicle extends PanacheEntity {
    @NotBlank
    @Column(nullable = false)
    public String make;
    @NotBlank
    @Column(nullable = false)
    public String model;
    @NotNull
    @Min(1886)
    @Column(name = "vehicle_year", nullable = false)
    public Integer year;
    @NotBlank
    @Column(nullable = false, unique = true, length = 10)
    public String plate;
    public String color;
    @Column(nullable = false)
    public LocalDateTime createdAt;
    @Column(nullable = false)
    public LocalDateTime updatedAt;
    @PrePersist
    void prePersist() { createdAt = updatedAt = LocalDateTime.now(); }
    @PreUpdate
    void preUpdate() { updatedAt = LocalDateTime.now(); }
}