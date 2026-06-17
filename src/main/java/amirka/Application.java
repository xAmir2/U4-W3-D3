package amirka;

import amirka.dao.AttendanceDAO;
import amirka.dao.EventDAO;
import amirka.dao.LocationDAO;
import amirka.dao.PersonDAO;
import amirka.entities.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    public static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("u4w3d3pu");

    public static void main(String[] args) {
        EntityManager em = emf.createEntityManager();


        PersonDAO personDAO = new PersonDAO(em);
        LocationDAO locationDAO = new LocationDAO(em);
        EventDAO eventDAO = new EventDAO(em);
        AttendanceDAO attendanceDAO = new AttendanceDAO(em);


        Location location = new Location("Stadium", "Milan");
        locationDAO.save(location);

        Person person = new Person(
                "Mario",
                "Rossi",
                "mario.rossi@email.com",
                LocalDate.of(2000, 5, 10),
                Gender.MALE,
                null
        );
        personDAO.save(person);


        Event event = new Event(
                "Football Match",
                LocalDate.of(2026, 7, 20),
                "Big match Milan vs Inter",
                EventType.PRIVATE,
                50000,
                location
        );
        eventDAO.save(event);


        Attendance attendance = new Attendance(
                person,
                event,
                AttendanceStatus.CONFIRMED
        );
        attendanceDAO.save(attendance);

        System.out.println("All entities created successfully!");
    }
}
