package net.projectsync.eventmanagement_api.controller;

import net.projectsync.eventmanagement_api.controller.exceptions.NotCheckedInException;
import net.projectsync.eventmanagement_api.entities.Participant;
import net.projectsync.eventmanagement_api.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.PersistentEntityResource;
import org.springframework.data.rest.webmvc.PersistentEntityResourceAssembler;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RepositoryRestController
public class CheckOutController {

    @Autowired
    private ParticipantRepository participantRepository;

    @PostMapping("/events/checkout/{id}")
    public ResponseEntity<PersistentEntityResource> checkout(@PathVariable Long id, PersistentEntityResourceAssembler assembler) {

        Participant participant = participantRepository.findById(id).get();
        if (participant != null) {
            if (!participant.getCheckedIn()) {
                throw new NotCheckedInException();
            }
            participant.setCheckedIn(false);
            participantRepository.save(participant);
        }

        // Convert database entities to HAL resources compatible with REST
        return ResponseEntity.ok(assembler.toModel(participant));
    }
}

