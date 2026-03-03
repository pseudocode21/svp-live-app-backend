package com.svplive.svp_live_backend.controller;

import com.svplive.svp_live_backend.dto.EmployeeDto;
import com.svplive.svp_live_backend.dto.MachineDto;
import com.svplive.svp_live_backend.dto.ShiftDto;
import com.svplive.svp_live_backend.dto.WorkOrderDto;
import com.svplive.svp_live_backend.service.ErpService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/erp")
@RequiredArgsConstructor
public class ErpController {

    private final ErpService erpService;

    @GetMapping("/workorders")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<WorkOrderDto> getWorkOrders() {
        return erpService.getPendingWorkOrders();
    }

    @GetMapping("/employees")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<EmployeeDto> getEmployees() {
        return erpService.getEmployees();
    }

    @GetMapping("/machines")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<MachineDto> getMachines() {
        return erpService.getMachines();
    }

    @GetMapping("/shifts")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<ShiftDto> getShifts() {
        return erpService.getShifts();
    }
}
