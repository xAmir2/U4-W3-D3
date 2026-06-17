package amirka.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity

@Table(name = "location")
public class Location {
    @Id
    @GeneratedValue
    @Column(name = "location_id")
    private UUID id;
    @Column(name = "name")
    private String name;
    @Column(name = "city")
    private String city;

    public Location() {
    }

    public Location(String name, String city) {
        this.name = name;
        this.city = city;
    }

}
