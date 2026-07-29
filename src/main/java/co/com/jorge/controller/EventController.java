package co.com.jorge.controller;

import co.com.jorge.dto.EventReqDto;
import co.com.jorge.dto.EventRespDto;
import co.com.jorge.dto.mapper.EventMapper;
import co.com.jorge.service.IEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final IEventService eventService;
    private final EventMapper eventMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<EventRespDto>> getAllEvents() {
        return ResponseEntity.ok(eventMapper.toEventRespDtoList(eventService.getAllEvents()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<EventRespDto> getEventById(@PathVariable("id") Long id) {
        EventRespDto event = eventMapper.toEventRespDto(eventService.getEventById(id));
        return ResponseEntity.ok(event);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventRespDto> createEvent(@Valid @RequestBody EventReqDto request) {
        EventRespDto createdEvent = eventMapper.toEventRespDto(
                eventService.createEvent(eventMapper.toEvent(request)));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventRespDto> updateEvent(@Valid @RequestBody EventReqDto request,
                                                    @PathVariable("id") Long id) {
        EventRespDto updatedEvent = eventMapper.toEventRespDto(
                eventService.updateEvent(id, eventMapper.toEvent(request)));
        return ResponseEntity.ok(updatedEvent);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEvent(@PathVariable("id") Long id) {
        eventService.deleteEventById(id);
        return ResponseEntity.noContent().build();
    }
}
