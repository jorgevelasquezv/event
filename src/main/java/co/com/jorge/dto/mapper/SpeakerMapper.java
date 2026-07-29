package co.com.jorge.dto.mapper;

import co.com.jorge.domain.Speaker;
import co.com.jorge.dto.SpeakerDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpeakerMapper {
    SpeakerDto toDto(Speaker speaker);
    Speaker toEntity(SpeakerDto speakerDto);
}
