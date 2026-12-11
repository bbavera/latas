package bbavera.latas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "can_photos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CanPhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "can_edition_id", nullable = false)
    private CanEdition canEdition;

    @Column(nullable = false, length = 255)
    private String fileName;

    @Column(length = 40)
    private String photoType; // Ej: "FRONT", "BACK", "BARCODE"

    @Column(nullable = false, updatable = false)
    private LocalDateTime uploadedAt;

    @PrePersist
    protected void onCreate() {
        this.uploadedAt = LocalDateTime.now();
    }
}