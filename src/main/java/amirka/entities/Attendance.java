package amirka.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "Attendance")
public class Attendance {
    @Id
    @GeneratedValue
    @Column(name = "attendance_id")
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;

    public Attendance() {
    }

    public Attendance(Person person, Event event, AttendanceStatus status) {
        this.person = person;
        this.event = event;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public Event getEvent() {
        return event;
    }

    public Person getPerson() {
        return person;
    }

    @Override
    public String toString() {
        return "Attendance{" +
                "id=" + id +
                ", person=" + person +
                ", event=" + event +
                ", status=" + status +
                '}';
    }
}
