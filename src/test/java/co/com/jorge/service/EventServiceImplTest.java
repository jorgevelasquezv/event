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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceImplTest {

    @Mock
    private EventRepository eventRepository;
    @Mock
    private ICategoryService categoryService;
    @Mock
    private ISpeakerService speakerService;
    @Mock
    private EventMapper eventMapper;
    @Mock
    private SpeakerMapper speakerMapper;

    @InjectMocks
    private EventServiceImpl eventService;

    private Event event;
    private EventReqDto eventReqDto;
    private EventRespDto eventRespDto;
    private Category category;
    private Speaker speakerOne;
    private Speaker speakerTwo;
    private Pageable pageable;

    @BeforeEach
    void setUp() {
        category = Category.builder()
                .id(1L)
                .name("Conference")
                .description("Conference description")
                .build();
        speakerOne = Speaker.builder()
                .id(10L)
                .name("John Doe")
                .email("john@example.com")
                .bio("John bio")
                .build();
        speakerTwo = Speaker.builder()
                .id(11L)
                .name("Jane Smith")
                .email("jane@example.com")
                .bio("Jane bio")
                .build();

        event = Event.builder()
                .id(1L)
                .name("Spring Boot Conference")
                .date(LocalDate.of(2023, 10, 26))
                .location("Online")
                .category(category)
                .speakers(Set.of(speakerOne,speakerTwo))
                .build();

        eventReqDto = EventReqDto.builder()
                .name("Spring Boot Conference")
                .date(LocalDate.of(2023, 10 , 26))
                .location("Online")
                .categoryId(1L)
                .speakersIds(Set.of(10L, 11L))
                .build();

        eventRespDto = EventRespDto.builder()
                .id(1L)
                .name("Spring Boot Conference")
                .date(LocalDate.of(2023, 10 , 26))
                .location("Online")
                .categoryId(1L)
                .categoryName("Conference")
                .build();
    }

    @Test
    @DisplayName("Should return event when ID exists")
    void shouldReturnEventWhenIdExists(){
        when(eventRepository.findById(anyLong())).thenReturn(Optional.of(event));
        when(eventMapper.toEventRespDto(event)).thenReturn(eventRespDto);

        var id = 1L;
        var foundEvent = eventService.getEventById(id);

        assertNotNull(foundEvent);
        assertEquals(event.getId(), foundEvent.getId());

        verify(eventRepository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Should throw resource not found exception when ID not exists")
    void shouldThrowResourceNotFoundExceptionWhenIdNotExists(){
        when(eventRepository.findById(anyLong())).thenReturn(Optional.empty());

        var id = 1L;

        var thrown = assertThrows(ResourceNotFountException.class, () -> eventService.getEventById(id));

        assertEquals("Event not found with id: " + id, thrown.getMessage());

        verify(eventRepository, times(1)).findById(id);
    }
}