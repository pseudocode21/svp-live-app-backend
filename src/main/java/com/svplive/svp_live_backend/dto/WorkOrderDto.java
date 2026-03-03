package com.svplive.svp_live_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WorkOrderDto {

    private Long id;
    private String workOrderNumber;
    private String itemName;
    private Double orderQtyMain;
    private Double pendingQtyMain;
}