package io.spring.kyc.service;

import io.spring.kyc.exception.KycException;
import io.spring.kyc.model.KycDto;
import io.spring.kyc.repo.KycRepository;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import static io.spring.kyc.utils.KycUtils.dataToDto;
import static io.spring.kyc.utils.KycUtils.dtoToData;

@Log4j2
@Service
public class KycService {

    private final KycRepository kycRepository;

    public KycService(KycRepository kycRepository) {
        this.kycRepository = kycRepository;
    }

    public KycDto getKycDto(long kycId) {
        if (!kycRepository.existsById(kycId)) {
            throw new KycException("Kyc data not found for " + kycId);
        }
        return dataToDto(kycRepository.getKycDataByKycId(kycId));
    }

    public KycDto createKyc(KycDto kycDto) {
        if (kycRepository.existsKycDataByMobile(kycDto.getMobile())) {
            throw new KycException("Kyc data already exists for mobile " + kycDto.getMobile());
        }
        return saveKycData(kycDto);
    }

    private KycDto saveKycData(KycDto kycDto) {
        if (kycDto.getAadhaar() == null && StringUtils.isBlank(kycDto.getPan())) {
            throw new KycException("Either PAN or AADHAAR is required");
        }
        if (!isValidAadhaar(kycDto.getAadhaar())) {
            throw new KycException("AADHAAR is not valid");
        }
        if (!isValidPAN(kycDto.getPan())) {
            throw new KycException("PAN is not valid");
        }
        kycRepository.save(dtoToData(kycDto));
        return dataToDto(kycRepository.getKycDataByKycId(kycDto.getKycId()));
    }

    public KycDto updateKyc(KycDto kycDto) {
        if (!kycRepository.existsById(kycDto.getKycId())) {
            throw new KycException("Kyc data not found for " + kycDto.getKycId());
        }
        return saveKycData(kycDto);
    }

    private boolean isValidAadhaar(Long aadhaar) {
        return aadhaar !=null; // TODO need to call aadhaar-service and validate
    }

    private boolean isValidPAN(String pan) {
        return StringUtils.isNotBlank(pan); // TODO need to call pan-service and validate
    }
}
