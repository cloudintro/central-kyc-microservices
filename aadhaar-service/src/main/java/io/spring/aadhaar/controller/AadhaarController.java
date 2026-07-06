package io.spring.aadhaar.controller;

import io.spring.aadhaar.model.AadhaarDto;
import io.spring.aadhaar.service.AadhaarService;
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
public class AadhaarController {

    private final AadhaarService aadhaarService;

    public AadhaarController(AadhaarService aadhaarService) {
        this.aadhaarService = aadhaarService;
    }

    @GetMapping("/{aadhaarId}")
    public ResponseEntity<AadhaarDto> getAadhaar(@PathVariable Long aadhaarId) {
        return ResponseEntity.ok(aadhaarService.getAadhaarDto(aadhaarId));
    }

    @PostMapping
    public ResponseEntity<AadhaarDto> createAadhaar(@Valid @RequestBody AadhaarDto aadhaarDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(aadhaarService.createAadhaar(aadhaarDto));
    }

    @PutMapping
    public ResponseEntity<AadhaarDto> updateAadhaar(@Valid @RequestBody AadhaarDto aadhaarDto) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(aadhaarService.updateAadhaar(aadhaarDto));
    }
}
