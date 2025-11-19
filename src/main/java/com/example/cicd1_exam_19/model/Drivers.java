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

    public Drivers(String driverName, String regNum, String email, int passengers) {
        DriverName = driverName;
        RegNum = regNum;
        Email = email;
        this.passengers = passengers;
    }

    @Email @NotBlank
    private String Email;

    public String getDriverName() {
        return DriverName;
    }

    public void setDriverName(String driverName) {
        DriverName = driverName;
    }

    public String getRegNum() {
        return RegNum;
    }

    public void setRegNum(String regNum) {
        RegNum = regNum;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    @NotBlank @Min(1) @Max(8)
    private int passengers;
}
