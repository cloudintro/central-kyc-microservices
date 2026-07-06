package io.spring.pan.service;

import io.spring.pan.exception.PanException;
import io.spring.pan.model.PanDto;
import io.spring.pan.repo.PanRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import static io.spring.pan.utils.PanUtils.dataToDto;
import static io.spring.pan.utils.PanUtils.dtoToData;

@Log4j2
@Service
public class PanService {

    private final PanRepository panRepository;

    public PanService(PanRepository panRepository) {
        this.panRepository = panRepository;
    }

    public PanDto getPanDto(String panId) {
        if (!panRepository.existsById(panId)) {
            throw new PanException("Pan data not found for " + panId);
        }
        return dataToDto(panRepository.getPanDataByPanId(panId));
    }

    public PanDto createPan(PanDto panDto) {
        if (panRepository.existsPanDataByMobile(panDto.getMobile())) {
            throw new PanException("Pan data already exists for mobile " + panDto.getMobile());
        }
        return savePanData(panDto);
    }

    public PanDto updatePan(PanDto panDto) {
        if (!panRepository.existsById(panDto.getPanId())) {
            throw new PanException("Pan data not found for " + panDto.getPanId());
        }
        return savePanData(panDto);
    }

    private PanDto savePanData(PanDto panDto) {
        panRepository.save(dtoToData(panDto));
        return dataToDto(panRepository.getPanDataByPanId(panDto.getPanId()));
    }
}
