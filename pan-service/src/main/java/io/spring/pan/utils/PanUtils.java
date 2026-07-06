package io.spring.pan.utils;

import io.spring.pan.model.PanData;
import io.spring.pan.model.PanDto;

import java.util.Objects;
import java.util.Random;

public class PanUtils {
    private PanUtils() {
        // private constructor
    }

    public static PanDto dataToDto(PanData panData) {
        return PanDto.builder()
                .panId(panData.getPanId())
                .name(panData.getName())
                .mobile(panData.getMobile())
                .build();
    }

    public static PanData dtoToData(PanDto panDto) {
        if (Objects.isNull(panDto.getPanId())) {
            panDto.setPanId(generateNewPanId());
        }
        return PanData.builder()
                .panId(panDto.getPanId())
                .name(panDto.getName())
                .mobile(panDto.getMobile())
                .build();
    }

    private static String generateNewPanId() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();

        // 1. Generate 5 random uppercase letters
        for (int i = 0; i < 5; i++) {
            sb.append((char) ('A' + rnd.nextInt(26)));
        }

        // 2. Generate 4 random digits
        for (int i = 0; i < 4; i++) {
            sb.append(rnd.nextInt(10));
        }

        // 3. Generate 1 random uppercase letter
        sb.append((char) ('A' + rnd.nextInt(26)));

        return sb.toString();
    }
}
