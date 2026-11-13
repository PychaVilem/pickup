package cz.esnhk.pickup.planning;
import cz.esnhk.pickup.common.Region;
import jakarta.persistence.*;

@Entity
public class PlanningConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int toleranceMinutes;
    private int tripDurtaionMinutes;
    private int maxTripsPerMemberPerDay;
    private int maxStudentsPerMember;

    @Enumerated(EnumType.STRING)
    private Region region;

    protected PlanningConfig() {}



}
