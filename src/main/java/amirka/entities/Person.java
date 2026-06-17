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
    @Column(name = "person_id")
    private UUID id;
    @Column(name = "first_name", nullable = false)
    private String name;
    @Column(name = "last_name")
    private String surname;
    @Column(name = "email")
    private String email;
    @Column(name = "birth_date")
    private LocalDate birthDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;
    @OneToMany(mappedBy = "person")
    private List<Attendance> attendanceList;

    public Person() {
    }

    public Person(String name, String surname, String email, LocalDate birthDate, Gender gender, List<Attendance> attendanceList) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.birthDate = birthDate;
        this.gender = gender;
        this.attendanceList = attendanceList;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public List<Attendance> getAttendanceList() {
        return attendanceList;
    }

    public String getSurname() {
        return surname;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", birthDate=" + birthDate +
                ", gender=" + gender +
                ", attendanceList=" + attendanceList +
                '}';
    }
}

