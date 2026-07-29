package co.com.jorge.service;

import co.com.jorge.domain.Event;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService{
    private final EventRepository eventRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Event getEventById(Long id) {
        return eventRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFountException("Event not found with id: " + id));
    }

    @Override
    @Transactional
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    @Transactional
    public Event updateEvent(Long id, Event event) {
        return eventRepository.findById(id)
                .map(existingEvent ->
                     eventRepository.save(
                             event.toBuilder()
                                     .id(existingEvent.getId())
                                     .build()))
                .orElseThrow(() -> new ResourceNotFountException("Event not found with id: " + id));
    }

    @Override
    @Transactional
    public void deleteEventById(Long id) {
        eventRepository.delete(this.getEventById(id));
    }
}
