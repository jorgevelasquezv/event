package co.com.jorge.service;

import co.com.jorge.dto.SpeakerReqDto;
import co.com.jorge.dto.SpeakerRespDto;

import java.util.List;

public interface ISpeakerService {
    List<SpeakerRespDto> findAll();
    SpeakerRespDto findById(Long id);
    SpeakerRespDto save(SpeakerReqDto speakerReqDto);
    SpeakerRespDto update(Long id, SpeakerReqDto speakerReqDto);
    void deleteById(Long id);
}
