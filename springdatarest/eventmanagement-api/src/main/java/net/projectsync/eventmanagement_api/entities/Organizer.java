package net.projectsync.eventmanagement_api.entities;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import java.util.Objects;
import java.util.Set;

@Entity
public class Organizer extends AbstractEntity {

    private String name;

    // @OneToMany(Cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "organizer")
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "organizer")
    private Set<Event> events;
    // private Set<Event> events = new HashSet<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Event> getEvents() {
        return events;
    }

    public void setEvents(Set<Event> events) {
        this.events = events;
    }

    @Override
    public boolean equals(Object obj) {
        return Objects.equals(id, ((Organizer) obj).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Exposing Id --> violates REST Principle
    public Long getResourceId() {
        return this.id;
    }
}
