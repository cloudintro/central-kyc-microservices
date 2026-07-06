package io.spring.kyc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KycData {
    @Id
    private long kycId;
    private String name;
    private Long mobile;
    private String email;
    private Long aadhaar;
    private String pan;
}
