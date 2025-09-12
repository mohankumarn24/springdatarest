package net.projectsync.eventmanagement_api.entities.projections;

import net.projectsync.eventmanagement_api.entities.Event;
import org.springframework.data.rest.core.config.Projection;
import java.time.Instant;
import java.time.ZonedDateTime;

// this annotation tells that this projection should work on Event class
@Projection(name = "partial", types = {Event.class })
public interface PartialEventProjection {

    String getName();

    ZonedDateTime getStartTime();

    ZonedDateTime getEndTime();

    // this field was ignored in AbstractEntity class. Adding this method in this class makes the field 'created' visible in response
    Instant getCreated();
}
