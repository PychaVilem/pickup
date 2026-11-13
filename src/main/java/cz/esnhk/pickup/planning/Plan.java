package cz.esnhk.pickup.planning;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @OneToMany (mappedBy = "plan")
    private Set<Trip> trips = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private PlanStatus status;

}
