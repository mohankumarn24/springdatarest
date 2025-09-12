package com.bharath.eventmanagement.repos;

import com.bharath.eventmanagement.entities.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {

}
