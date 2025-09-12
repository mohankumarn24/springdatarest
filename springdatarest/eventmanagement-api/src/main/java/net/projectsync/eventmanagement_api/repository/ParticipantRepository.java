package net.projectsync.eventmanagement_api.repository;

import net.projectsync.eventmanagement_api.entities.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

}
