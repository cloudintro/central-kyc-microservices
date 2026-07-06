package io.spring.aadhaar.utils;

import io.spring.aadhaar.model.AadhaarData;
import io.spring.aadhaar.model.AadhaarDto;

import java.util.Objects;
import java.util.Random;

public class AadhaarUtils {
    private AadhaarUtils() {
        // private constructor
    }

    public static AadhaarDto dataToDto(AadhaarData aadhaarData) {
        return AadhaarDto.builder()
                .aadhaarId(aadhaarData.getAadhaarId())
                .name(aadhaarData.getName())
                .mobile(aadhaarData.getMobile())
                .build();
    }

    public static AadhaarData dtoToData(AadhaarDto aadhaarDto) {
        if (Objects.isNull(aadhaarDto.getAadhaarId())) {
            aadhaarDto.setAadhaarId(generateNewAadhaarId());
        }
        return AadhaarData.builder()
                .aadhaarId(aadhaarDto.getAadhaarId())
                .name(aadhaarDto.getName())
                .mobile(aadhaarDto.getMobile())
                .build();
    }

    private static long generateNewAadhaarId() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();

        // Generate 12 random digits
        for (int i = 0; i < 12; i++) {
            sb.append(rnd.nextInt(10));
        }
        return Long.parseLong(sb.toString());
    }
}
