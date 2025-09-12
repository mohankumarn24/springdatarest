package net.projectsync.eventmanagement_api.repository;

import net.projectsync.eventmanagement_api.entities.Organizer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizerRepository extends JpaRepository<Organizer, Long> {

}
