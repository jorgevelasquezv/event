package co.com.jorge.dto;

import co.com.jorge.domain.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.Set;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class UserRespDto {
    private Long id;
    private String username;
    private String email;
    private boolean enabled;
    private Set<Role> roles;
    private Set<EventSummaryDto> attendedEvents;
}
