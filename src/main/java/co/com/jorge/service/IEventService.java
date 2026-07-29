package co.com.jorge.service;

import co.com.jorge.dto.EventReqDto;
import co.com.jorge.dto.EventRespDto;

import java.util.List;

public interface IEventService {
    List<EventRespDto> getAllEvents();
    EventRespDto getEventById(Long id);
    EventRespDto createEvent(EventReqDto eventReqDto);
    EventRespDto updateEvent(Long id, EventReqDto eventReqDto);
    void deleteEventById(Long id);
}
