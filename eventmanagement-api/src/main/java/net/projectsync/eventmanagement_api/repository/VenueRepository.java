package net.projectsync.eventmanagement_api.repository;

import net.projectsync.eventmanagement_api.entities.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {

}
