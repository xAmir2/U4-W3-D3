package amirka.dao;

import amirka.entities.Event;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class EventDAO {
    private final EntityManager entityManager;

    public EventDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Event newEvent) {

        // We create a transaction to be able to edit DB
        EntityTransaction transaction = this.entityManager.getTransaction();
        // We start the transaction
        transaction.begin();
        // As newEvents isn't MANAGED we use persist
        this.entityManager.persist(newEvent);
        // Commit syncs with PersistenceContext with DB
        transaction.commit();

        System.out.println("Event " + newEvent + " was saved!");
    }

    public Event getById(UUID id) {
        Event event = this.entityManager.find(Event.class, id);
        if (event == null) throw new NotFound(id);
        return event;
    }

    public void deleteById(UUID id) {
        // We look for the even using ID
        Event event = this.getById(id);
        // We create a transaction
        EntityTransaction transaction = this.entityManager.getTransaction();
        // We start the transaction
        transaction.begin();
        // We let EntityManager know to delete the event from DB
        this.entityManager.remove(event);
        // Commit syncs with PersistenceContext with DB
        transaction.commit();
        System.out.println("Event " + event + " has been deleted from DB!");
    }
}