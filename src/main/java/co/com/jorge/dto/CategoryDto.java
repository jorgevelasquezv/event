package co.com.jorge.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class CategoryDto {
    private Long id;
    private String name;
    private String description;
}
