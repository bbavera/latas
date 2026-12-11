package bbavera.latas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "drink_types")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DrinkType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;
}