package net.projectsync.eventmanagement_api.entities.projections;

import net.projectsync.eventmanagement_api.entities.Venue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "virtual", types = {Venue.class })
public interface StreetAddressProjection {

    // combines two fields together in response
    @Value("#{target.streetAddress} #{target.streetAddress2}")
    String getCompleteStreetAddress();
}

