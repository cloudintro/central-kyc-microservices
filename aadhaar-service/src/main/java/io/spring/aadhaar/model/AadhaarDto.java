package io.spring.aadhaar.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.ReadOnlyProperty;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AadhaarDto {
    @Min(value = 100000000000L, message = "Invalid Aadhaar number")
    @Max(value = 999999999999L, message = "Invalid Aadhaar number")
    private Long aadhaarId;

    @NotBlank(message = "Name can not be blank")
    @Size(min = 3, max = 30, message = "Name must be between 3 to 30 characters")
    private String name;

    @Min(value = 1000000000L, message = "Invalid mobile number")
    @Max(value = 9999999999L, message = "Invalid mobile number")
    private Long mobile;
}
