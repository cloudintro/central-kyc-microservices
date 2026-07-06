package io.spring.pan.controller;

import io.spring.pan.model.PanDto;
import io.spring.pan.service.PanService;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/v1")
public class PanController {

    private final PanService panService;

    public PanController(PanService panService) {
        this.panService = panService;
    }

    @GetMapping("/{panId}")
    public ResponseEntity<PanDto> getPan(@PathVariable String panId) {
        return ResponseEntity.ok(panService.getPanDto(panId));
    }

    @PostMapping
    public ResponseEntity<PanDto> createPan(@Valid @RequestBody PanDto panDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(panService.createPan(panDto));
    }

    @PutMapping
    public ResponseEntity<PanDto> updatePan(@Valid @RequestBody PanDto panDto) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(panService.updatePan(panDto));
    }
}
