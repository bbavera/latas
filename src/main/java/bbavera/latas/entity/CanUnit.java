package bbavera.latas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "can_units")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CanUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "can_edition_id", nullable = false)
    private CanEdition canEdition;

    @Column(nullable = false)
    @Builder.Default
    private Boolean isDuplicate = false;

    @Column(length = 80)
    private String conditionStatus; // Ej: "Nueva", "Buen estado", "Abollada"

    @Column(length = 255)
    private String notes;

    private LocalDate acquiredDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.acquiredDate == null) {
            this.acquiredDate = LocalDate.now();
        }
    }
}