package co.com.jorge.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class EventSummaryDto {
    private Long id;
    private String name;
    private String location;
    private LocalDate date;
}
