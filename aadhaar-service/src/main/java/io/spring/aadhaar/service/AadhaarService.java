package io.spring.aadhaar.service;

import io.spring.aadhaar.exception.AadhaarException;
import io.spring.aadhaar.model.AadhaarDto;
import io.spring.aadhaar.repo.AadhaarRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import static io.spring.aadhaar.utils.AadhaarUtils.dataToDto;
import static io.spring.aadhaar.utils.AadhaarUtils.dtoToData;

@Log4j2
@Service
public class AadhaarService {

    private final AadhaarRepository aadhaarRepository;

    public AadhaarService(AadhaarRepository aadhaarRepository) {
        this.aadhaarRepository = aadhaarRepository;
    }

    public AadhaarDto getAadhaarDto(long aadhaarId) {
        if (!aadhaarRepository.existsById(aadhaarId)) {
            throw new AadhaarException("Aadhaar data not found for " + aadhaarId);
        }
        return dataToDto(aadhaarRepository.getAadhaarDataByAadhaarId(aadhaarId));
    }

    public AadhaarDto createAadhaar(AadhaarDto aadhaarDto) {
        if (aadhaarRepository.existsAadhaarDataByMobile(aadhaarDto.getMobile())) {
            throw new AadhaarException("Aadhaar data already exists for mobile " + aadhaarDto.getMobile());
        }
        return saveAadhaarData(aadhaarDto);
    }

    public AadhaarDto updateAadhaar(AadhaarDto aadhaarDto) {
        if (!aadhaarRepository.existsById(aadhaarDto.getAadhaarId())) {
            throw new AadhaarException("Aadhaar data not found for " + aadhaarDto.getAadhaarId());
        }
        return saveAadhaarData(aadhaarDto);
    }

    private AadhaarDto saveAadhaarData(AadhaarDto aadhaarDto) {
        aadhaarRepository.save(dtoToData(aadhaarDto));
        return dataToDto(aadhaarRepository.getAadhaarDataByAadhaarId(aadhaarDto.getAadhaarId()));
    }
}
