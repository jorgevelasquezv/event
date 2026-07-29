package co.com.jorge.security.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
public class JwtAuthResponseDto {
    private String accessToken;
    @Builder.Default
    private String tokenType = "Bearer ";
}
