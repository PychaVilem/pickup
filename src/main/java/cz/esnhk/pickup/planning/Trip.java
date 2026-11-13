package cz.esnhk.pickup.planning;

import cz.esnhk.pickup.common.Location;
import cz.esnhk.pickup.student.Student;
import cz.esnhk.pickup.member.Member;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private List<Member> members = new ArrayList<>();
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToMany
    private List<Location> stops = new ArrayList<>();


    @OneToMany(mappedBy = "trip")
    private List<Student> students = new ArrayList<>();

    @ManyToOne
    private Plan plan;

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Plan getPlan() {
        return plan;
    }

    public List<Location> getStops() {
        return stops;
    }

    public void setLocation(Location location) {
        stops.add(location);
    }

    public void addMember(Member member) {
        this.members.add(member);
        member.getTrips().add(this);
    }
    public void removeMember(Member member) {
        this.members.remove(member);
        member.getTrips().remove(this);

    }


    public List<Student> getStudents() {
        return students;
    }

    public List<Member> getMembers() {
        return members;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }


    public void setMembers(List<Member> members) {
        this.members = members;
    }

    protected Trip() {}
}
