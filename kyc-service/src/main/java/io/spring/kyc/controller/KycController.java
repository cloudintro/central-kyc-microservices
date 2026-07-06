package io.spring.kyc.controller;

import io.spring.kyc.model.KycDto;
import io.spring.kyc.service.KycService;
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
public class KycController {

    private final KycService kycService;

    public KycController(KycService kycService) {
        this.kycService = kycService;
    }

    @GetMapping("/{kycId}")
    public ResponseEntity<KycDto> getKyc(@PathVariable Long kycId) {
        return ResponseEntity.ok(kycService.getKycDto(kycId));
    }

    @PostMapping
    public ResponseEntity<KycDto> createKyc(@Valid @RequestBody KycDto kycDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(kycService.createKyc(kycDto));
    }

    @PutMapping
    public ResponseEntity<KycDto> updateKyc(@Valid @RequestBody KycDto kycDto) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(kycService.updateKyc(kycDto));
    }
}
