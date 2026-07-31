package co.com.jorge.dto.mapper;

import co.com.jorge.domain.Speaker;
import co.com.jorge.dto.SpeakerReqDto;
import co.com.jorge.dto.SpeakerRespDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SpeakerMapper {
    SpeakerRespDto toDto(Speaker speaker);

    @Mapping(target = "id", ignore = true)
    Speaker toEntity(SpeakerRespDto speakerRespDto);

    List<SpeakerRespDto> toDtoList(List<Speaker> speakers);

    @Mapping(target = "id", ignore = true)
    void updateSpeakerFromDto(SpeakerReqDto speakerReqDto, @MappingTarget Speaker speaker);

    Speaker toEntity(SpeakerReqDto speakerReqDto);

    Speaker toEntityFromRespDto(SpeakerRespDto speakerRespDto);
}
