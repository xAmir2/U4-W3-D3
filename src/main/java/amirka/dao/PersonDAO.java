package amirka.dao;

import amirka.entities.Person;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class PersonDAO {

    private final EntityManager entityManager;

    public PersonDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Person newPerson) {

        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();

        this.entityManager.persist(newPerson);

        transaction.commit();

        System.out.println("Person " + newPerson + " was saved!");
    }

    public Person getById(UUID id) {
        Person person = this.entityManager.find(Person.class, id);
        if (person == null) throw new NotFound(id);
        return person;
    }
}