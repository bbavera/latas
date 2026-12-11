package bbavera.latas.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "container_sizes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ContainerSize {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String label;

    @Column(nullable = false)
    private Integer volumeMl;
}