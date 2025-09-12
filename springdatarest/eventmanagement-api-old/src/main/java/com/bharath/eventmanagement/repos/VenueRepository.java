package com.bharath.eventmanagement.repos;

import com.bharath.eventmanagement.entities.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {

}
