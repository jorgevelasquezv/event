package co.com.jorge.service;

import co.com.jorge.domain.Event;
import co.com.jorge.dto.EventReqDto;
import co.com.jorge.dto.EventRespDto;
import co.com.jorge.dto.mapper.EventMapper;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService{
    public static final String EVENT_NOT_FOUND_WITH_ID = "Event not found with id: ";
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    @Override
    @Transactional(readOnly = true)
    public List<EventRespDto> getAllEvents() {
        return eventMapper.toEventRespDtoList(eventRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public EventRespDto getEventById(Long id) {
        return eventRepository
                .findById(id)
                .map(eventMapper::toEventRespDto)
                .orElseThrow(() -> new ResourceNotFountException(EVENT_NOT_FOUND_WITH_ID + id));
    }

    @Override
    @Transactional
    public EventRespDto createEvent(EventReqDto eventReqDto) {
        Event event = eventMapper.toEvent(eventReqDto);
        Event savedEvent = eventRepository.save(event);
        return eventMapper.toEventRespDto(savedEvent);
    }

    @Override
    @Transactional
    public EventRespDto updateEvent(Long id, EventReqDto eventReqDto) {
        return eventRepository.findById(id)
                .map(existingEvent -> {
                    eventMapper.updateEventFromDto(eventReqDto, existingEvent);
                    Event updatedEvent = eventRepository.save(existingEvent);
                    return eventMapper.toEventRespDto(updatedEvent);
                })
                .orElseThrow(() -> new ResourceNotFountException(EVENT_NOT_FOUND_WITH_ID + id));
    }

    @Override
    @Transactional
    public void deleteEventById(Long id) {
      eventRepository.findById(id)
              .map(event -> {
                  eventRepository.delete(event);
                  return event;
              })
              .orElseThrow(() -> new ResourceNotFountException(EVENT_NOT_FOUND_WITH_ID + id));
    }
}
