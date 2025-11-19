package com.example.cicd1_exam_19.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class Drivers {

    @NotBlank
    private String DriverName;

    @NotBlank @Pattern(regexp = "[0-9]{2,3}-[A-Z]{1,2}-[0-9]{1,6}")
    private String RegNum;

    @Email @NotBlank
    private String Email;

    @NotBlank @Min(1) @Max(8)
    private int passengers;
}
