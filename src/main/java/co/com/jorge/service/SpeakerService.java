package co.com.jorge.service;

import co.com.jorge.dto.SpeakerReqDto;
import co.com.jorge.dto.SpeakerRespDto;
import co.com.jorge.dto.mapper.SpeakerMapper;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.SpeakerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeakerService implements ISpeakerService {
    private final SpeakerRepository speakerRepository;
    private final SpeakerMapper speakerMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SpeakerRespDto> findAll() {
        return speakerRepository.findAll().stream()
                .map(speakerMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SpeakerRespDto findById(Long id) {
        return speakerRepository.findById(id)
                .map(speakerMapper::toDto)
                .orElseThrow(() -> new ResourceNotFountException("Speaker not found with id: " + id));
    }

    @Override
    @Transactional
    public SpeakerRespDto save(SpeakerReqDto speakerReqDto) {
        return speakerMapper.toDto(speakerRepository.save(speakerMapper.toEntity(speakerReqDto)));
    }

    @Override
    @Transactional
    public SpeakerRespDto update(Long id, SpeakerReqDto speakerReqDto) {
        return speakerRepository.findById(id)
                .map(existingSpeaker -> speakerRepository.save(existingSpeaker.toBuilder()
                        .name(speakerReqDto.getName())
                        .bio(speakerReqDto.getBio())
                        .email(speakerReqDto.getEmail())
                        .build()))
                .map(speakerMapper::toDto)
                .orElseThrow(() -> new ResourceNotFountException("Speaker not found with id: " + id));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        speakerRepository.findById(id)
                .ifPresentOrElse(speakerRepository::delete, () -> {
                    throw new ResourceNotFountException("Speaker not found with id: " + id);
                });
    }
}
