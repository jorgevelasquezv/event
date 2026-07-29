package co.com.jorge.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class EventRespDto {
    private Long id;
    private String name;
    private LocalDate date;
    private String location;
    private Long categoryId;
    private String categoryName;
    private Set<SpeakerRespDto> speakersDto;
}
