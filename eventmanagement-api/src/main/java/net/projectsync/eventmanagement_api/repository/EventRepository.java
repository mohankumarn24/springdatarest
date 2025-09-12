package net.projectsync.eventmanagement_api.repository;

import net.projectsync.eventmanagement_api.entities.Event;
import net.projectsync.eventmanagement_api.entities.projections.PartialEventProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.time.ZoneId;
import java.util.List;

// excerpts: apply partial projection whenever collections are returned from this class by the finder methods
// Uncomment to enable Excerpts
// @RepositoryRestResource(excerptProjection= PartialEventProjection.class)
public interface EventRepository extends JpaRepository<Event, Long> {

    // Page<Event> findByName(@Param("name") String name, Pageable pageable); --> Pagination supported
    List<Event> findByName(@Param("name") String name);

    Page<Event> findByDescriptionAndZoneId(@Param("description") String description, @Param("zoneId") ZoneId zoneId, Pageable pageable);
}
