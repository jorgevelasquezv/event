package co.com.jorge.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class EventReqDto {
    @NotBlank(message = "Name is mandatory")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;
    @NotNull(message = "Date is mandatory")
    private LocalDate date;
    @NotBlank(message = "Location is mandatory")
    @Size(min = 3, max = 100, message = "Location must be between 3 and 100 characters")
    private String location;
    @NotNull(message = "Category ID is mandatory")
    private Long categoryId;
    private Set<Long> speakersIds;
}
