package amirka.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue
    @Column(name = "document_id")
    private UUID id;
    @Column(name = "first_name", nullable = false)
    private String name;
    @Column(name = "last_name")
    private String surname;
    @Column(name = "email")
    private String email;
    @Column(name = "birth_date")
    private LocalDate birtDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;
    @OneToMany(mappedBy = "person")
    private List<Attendance> attendanceList;
}
