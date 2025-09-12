package net.projectsync.eventmanagement_api.controller;

import net.projectsync.eventmanagement_api.controller.exceptions.AlreadyCheckedInException;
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
public class CheckInController {

    @Autowired
    private ParticipantRepository participantRepository;

    @PostMapping("/events/checkin/{id}")
    public ResponseEntity<PersistentEntityResource> checkIn(@PathVariable Long id, PersistentEntityResourceAssembler assembler) {

        Participant participant = participantRepository.findById(id).get();
        if (participant != null) {
            if (participant.getCheckedIn()) {
                throw new AlreadyCheckedInException();
            }
            participant.setCheckedIn(true);
            participantRepository.save(participant);
        }

        // Convert database entities to HAL resources compatible with REST
        return ResponseEntity.ok(assembler.toModel(participant));
    }
}