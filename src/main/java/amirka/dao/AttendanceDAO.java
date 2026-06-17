package amirka.dao;

import amirka.entities.Attendance;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class AttendanceDAO {

    private final EntityManager entityManager;

    public AttendanceDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Attendance newAttendance) {

        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();

        this.entityManager.persist(newAttendance);

        transaction.commit();

        System.out.println("Attendance " + newAttendance + " was saved!");
    }

    public Attendance getById(UUID id) {
        Attendance attendance = this.entityManager.find(Attendance.class, id);
        if (attendance == null) throw new NotFound(id);
        return attendance;
    }
}