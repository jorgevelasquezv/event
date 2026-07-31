package co.com.jorge.service;

import co.com.jorge.domain.Category;
import co.com.jorge.domain.Event;
import co.com.jorge.domain.Speaker;
import co.com.jorge.dto.EventReqDto;
import co.com.jorge.dto.EventRespDto;
import co.com.jorge.dto.mapper.EventMapper;
import co.com.jorge.dto.mapper.SpeakerMapper;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService{
    public static final String EVENT_NOT_FOUND_WITH_ID = "Event not found with id: ";
    private final EventRepository eventRepository;
    private final ICategoryService categoryService;
    private final ISpeakerService speakerService;
    private final EventMapper eventMapper;
    private final SpeakerMapper speakerMapper;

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
        Category category = categoryService.findById(eventReqDto.getCategoryId());

        if(eventReqDto.getSpeakersIds() != null && !eventReqDto.getSpeakersIds().isEmpty()) {
            eventReqDto.getSpeakersIds().stream()
                    .map(speakerService::findById)
                    .map(speakerMapper::toEntityFromRespDto)
                    .forEach(event::addSpeaker);
        }

        Event savedEvent = eventRepository.save(event.toBuilder()
                .category(category)
                .build());
        return eventMapper.toEventRespDto(savedEvent);
    }

    @Override
    @Transactional
    public EventRespDto updateEvent(Long id, EventReqDto eventReqDto) {
        return eventRepository.findById(id)
                .map(existingEvent -> {
                    eventMapper.updateEventFromDto(eventReqDto, existingEvent);
                    if(existingEvent.getCategory().getId() != null
                            && !existingEvent.getCategory().getId().equals(eventReqDto.getCategoryId())) {
                        Category category = categoryService.findById(eventReqDto.getCategoryId());
                        existingEvent.updateCategory(category);
                    }
                    if(eventReqDto.getSpeakersIds() != null && !eventReqDto.getSpeakersIds().isEmpty()) {
                        eventReqDto.getSpeakersIds().stream()
                                .map(speakerService::findById)
                                .map(speakerMapper::toEntityFromRespDto)
                                .forEach(existingEvent::addSpeaker);
                    }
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
