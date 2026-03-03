package com.svplive.svp_live_backend.dto;

import lombok.Data;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;

@Data
public class ProductionEntryRequest {
    @NotNull
    private LocalDateTime productionStartDateTime;
    @NotNull
    private LocalDateTime productionEndDateTime;

    private Long shiftId;
    private Long machineId;
    private Long operatorId;
    private Long workOrderId;

    private Double qtyCompletedMain;
    private Double qtyCompletedAlt;

    private Double boxWeight;
    private Double grossWeight;

    private String packingNo;
    private Integer noOfJoints;
    private String itemSpecification;
    private Long helperId;
}
