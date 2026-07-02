package com.vehiclegateway.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDataDto {

    private String vehicleId;
    private String timestamp;
    private Double speed;
    private Double latitude;
    private Double longitude;
    private String status;
    private Integer fuelLevel;

}
