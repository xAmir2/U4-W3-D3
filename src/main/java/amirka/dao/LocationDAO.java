package amirka.dao;

import amirka.entities.Location;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class LocationDAO {

    private final EntityManager entityManager;

    public LocationDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Location newLocation) {

        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();

        this.entityManager.persist(newLocation);

        transaction.commit();

        System.out.println("Location " + newLocation + " was saved!");
    }

    public Location getById(UUID id) {
        Location location = this.entityManager.find(Location.class, id);
        if (location == null) throw new NotFound(id);
        return location;
    }
}