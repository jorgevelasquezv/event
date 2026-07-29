package co.com.jorge.service;

import co.com.jorge.domain.Event;

import java.util.List;

public interface IEventService {
    List<Event> getAllEvents();
    Event getEventById(Long id);
    Event createEvent(Event event);
    Event updateEvent(Long id, Event event);
    void deleteEventById(Long id);
}
