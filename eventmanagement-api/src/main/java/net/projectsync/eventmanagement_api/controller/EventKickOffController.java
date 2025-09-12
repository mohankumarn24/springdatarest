package net.projectsync.eventmanagement_api.controller;

import net.projectsync.eventmanagement_api.entities.Event;
import net.projectsync.eventmanagement_api.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@RepositoryRestController
// @RepositoryRestController → No class-level @RequestMapping. Use method-level mappings only.
// @RequestMapping("/events")   // ❌ causes conflict
public class EventKickOffController {

    @Autowired
    private EventRepository eventRepository;

    @PostMapping("/events/start/{id}")
    public ResponseEntity start(@PathVariable Long id) {

        Optional<Event> eventOptional = eventRepository.findById(id);
        if (eventOptional.isEmpty()) {
            throw new ResourceNotFoundException();
        }

        Event event = eventOptional.get();
        event.setStarted(true);
        eventRepository.save(event);

        return ResponseEntity.ok(event.getName() + " has started");
    }
}