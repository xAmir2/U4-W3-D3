package amirka.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
// Creating table
@Table(name = "event")
public class Event {
    //Creating the various column of the table
    @Id
    @GeneratedValue
    @Column(name = "event_id")
    private UUID id;
    @Column(name = "event_title", nullable = false, length = 40)
    private String title;
    @Column(name = "event_date")
    private LocalDate date;
    @Column(name = "event_description", nullable = false, length = 100)
    private String description;
    @Column(name = "event_type", nullable = false)
    // Display events type as string
    @Enumerated(EnumType.STRING)
    private EventType eventType;
    @Column(name = "event_max_participants")
    private int maxParticipants;
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    // Creating empty constructor
    public Event() {
    }

    public Event(String title, LocalDate date, String description, EventType eventsType, int maxParticipants, Location location) {
        this.title = title;
        this.date = date;
        this.description = description;
        this.eventType = eventsType;
        this.maxParticipants = maxParticipants;
        this.location = location;
    }

    //Creating the various getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EventType getEventsType() {
        return eventType;
    }

    public void setEventsType(EventType eventsType) {
        this.eventType = eventsType;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public UUID getId() {
        return id;
    }

    public EventType getEventType() {
        return eventType;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", eventType=" + eventType +
                ", maxParticipants=" + maxParticipants +
                ", location=" + location +
                '}';
    }
}