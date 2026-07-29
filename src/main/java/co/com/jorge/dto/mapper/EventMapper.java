package co.com.jorge.dto.mapper;

import co.com.jorge.domain.Event;
import co.com.jorge.dto.EventReqDto;
import co.com.jorge.dto.EventRespDto;
import co.com.jorge.dto.EventSummaryDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventMapper {
    List<EventRespDto> toEventRespDtoList(List<Event> events);
    EventReqDto toEventReqDto(Event event);
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    @Mapping(target = "speakersDto", source = "speakers")
    EventRespDto toEventRespDto(Event event);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "speakers", ignore = true)
    @Mapping(target = "attendees", ignore = true)
    Event toEvent(EventReqDto eventReqDto);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "speakers", ignore = true)
    @Mapping(target = "attendees", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateEventFromDto(EventReqDto eventReqDto, @MappingTarget Event event);

    EventSummaryDto toSummaryDto(Event event);
    List<EventSummaryDto> toSummaryDtoList(List<Event> events);
}
