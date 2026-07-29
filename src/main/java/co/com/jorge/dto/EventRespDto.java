package co.com.jorge.dto;

import co.com.jorge.domain.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class EventRespDto {
    private Long id;
    private String name;
    private LocalDate date;
    private String location;
    private Category category;
    private List<SpeakerRespDto> speakersDto;
}
