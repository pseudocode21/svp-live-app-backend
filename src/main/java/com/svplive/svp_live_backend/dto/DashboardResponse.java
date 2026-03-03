package com.svplive.svp_live_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponse {

    private Long totalEntries;
    private Long todayEntries;
    private Double totalQtyProduced;
    private Double todayQtyProduced;
}