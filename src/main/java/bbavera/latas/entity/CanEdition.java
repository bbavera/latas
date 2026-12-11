package bbavera.latas.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "can_editions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CanEdition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String brand;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 120)
    private String flavor;

    @Column(length = 32)
    private String barcode;

    private Integer editionYear;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "drink_type_id", nullable = false)
    private DrinkType drinkType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "container_size_id", nullable = false)
    private ContainerSize containerSize;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}