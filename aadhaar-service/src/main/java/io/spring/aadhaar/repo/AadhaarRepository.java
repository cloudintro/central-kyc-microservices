package io.spring.aadhaar.repo;

import io.spring.aadhaar.model.AadhaarData;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AadhaarRepository extends JpaRepository<AadhaarData, Long> {
    AadhaarData getAadhaarDataByAadhaarId(long aadhaarId);

    boolean existsAadhaarDataByMobile(Long mobile);
}
