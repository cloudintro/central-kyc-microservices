package io.spring.kyc.repo;

import io.spring.kyc.model.KycData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KycRepository extends JpaRepository<KycData, Long> {
    KycData getKycDataByKycId(long kycId);

    boolean existsKycDataByMobile(Long mobile);
}
