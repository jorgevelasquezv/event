package co.com.jorge.controller;

import co.com.jorge.dto.SpeakerReqDto;
import co.com.jorge.dto.SpeakerRespDto;
import co.com.jorge.service.ISpeakerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/speakers")
@RequiredArgsConstructor
public class SpeakerController {
    private final ISpeakerService iSpeakerService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<SpeakerRespDto>> getAllSpeakers() {
        return ResponseEntity.ok(iSpeakerService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<SpeakerRespDto> getSpeakerById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(iSpeakerService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SpeakerRespDto> createSpeaker(@Valid @RequestBody SpeakerReqDto speakerReqDto) {
        return ResponseEntity.ok(iSpeakerService.save(speakerReqDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SpeakerRespDto> updateSpeaker(@PathVariable("id") Long id,
                                                        @Valid @RequestBody SpeakerReqDto speakerReqDto) {
        return ResponseEntity.ok(iSpeakerService.update(id, speakerReqDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSpeaker(@PathVariable("id") Long id) {
        iSpeakerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
