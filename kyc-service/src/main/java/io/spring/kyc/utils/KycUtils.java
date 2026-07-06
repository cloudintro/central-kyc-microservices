package io.spring.kyc.utils;

import io.micrometer.common.util.StringUtils;
import io.spring.kyc.model.KycData;
import io.spring.kyc.model.KycDto;

import java.util.Objects;
import java.util.random.RandomGenerator;

public class KycUtils {
    private KycUtils() {
        // private constructor
    }

    public static KycDto dataToDto(KycData kycData) {
        return KycDto.builder()
                .kycId(kycData.getKycId())
                .name(kycData.getName())
                .mobile(kycData.getMobile())
                .email(kycData.getEmail())
                .aadhaar(kycData.getAadhaar())
                .pan(kycData.getPan())
                .valid(StringUtils.isNotBlank(kycData.getPan()) || Objects.nonNull(kycData.getAadhaar()))
                .build();
    }

    public static KycData dtoToData(KycDto kycDto) {
        if (Objects.isNull(kycDto.getKycId())) {
            kycDto.setKycId(generateNewKycId());
        }
        return KycData.builder()
                .kycId(kycDto.getKycId())
                .name(kycDto.getName())
                .mobile(kycDto.getMobile())
                .email(kycDto.getEmail())
                .aadhaar(kycDto.getAadhaar())
                .pan(kycDto.getPan())
                .build();
    }

    private static long generateNewKycId() {
        return Math.abs(RandomGenerator.getDefault().nextLong());
    }
}
