package com.svplive.svp_live_backend.controller;

import com.svplive.svp_live_backend.dto.ProductionEntryRequest;
import com.svplive.svp_live_backend.entity.EntryLockSetting;
import com.svplive.svp_live_backend.entity.ProductionEntry;
import com.svplive.svp_live_backend.entity.User;
import com.svplive.svp_live_backend.repository.EntryLockSettingRepository;
import com.svplive.svp_live_backend.repository.ProductionEntryRepository;
import com.svplive.svp_live_backend.repository.UserRepository;
import com.svplive.svp_live_backend.service.ErpService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/production")
@RequiredArgsConstructor
@Transactional
public class ProductionEntryController {

    private final ProductionEntryRepository productionEntryRepository;
    private final UserRepository userRepository;
    private final EntryLockSettingRepository lockRepo;
    private final ErpService erpService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ProductionEntry createEntry(@Valid @RequestBody ProductionEntryRequest request) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        double netWeight = request.getGrossWeight() - request.getBoxWeight();

        ProductionEntry entry = ProductionEntry.builder()
                .productionStartDateTime(request.getProductionStartDateTime())
                .productionEndDateTime(request.getProductionEndDateTime())
                .shiftId(request.getShiftId())
                .machineId(request.getMachineId())
                .operatorId(request.getOperatorId())
                .workOrderId(request.getWorkOrderId())
                .qtyCompletedMain(request.getQtyCompletedMain())
                .qtyCompletedAlt(request.getQtyCompletedAlt())
                .grossWeight(request.getGrossWeight())
                .boxWeight(request.getBoxWeight())
                .netWeight(netWeight)
                .packingNo(request.getPackingNo())
                .noOfJoints(request.getNoOfJoints())
                .itemSpecification(request.getItemSpecification())
                .helperId(request.getHelperId())
                .user(user)
                .build();

        Map<String, Object> workOrder = erpService.getWorkOrderById(request.getWorkOrderId());

        Double orderQty = ((Number) workOrder.get("order_qty_main")).doubleValue();
        Double completedQty = ((Number) workOrder.get("completed_qty_main")).doubleValue();

        Double pendingQty = orderQty - completedQty;

        if (request.getQtyCompletedMain() > pendingQty) {
            throw new RuntimeException("Quantity cannot exceed pending order quantity");
        }
        ProductionEntry savedEntry = productionEntryRepository.save(entry);



        return savedEntry;
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public List<ProductionEntry> getMyEntries() {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return productionEntryRepository.findByUser(user);
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<ProductionEntry> getAllEntries() {
        return productionEntryRepository.findAll();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")

    public ProductionEntry updateEntry(@PathVariable Long id,
                                       @RequestBody ProductionEntryRequest request) {

        ProductionEntry entry = productionEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found"));

        EntryLockSetting setting = lockRepo.findByFormName("ZIPPER_PRODUCTION")
                .orElseThrow(() -> new RuntimeException("Lock rule not found"));

        if (entry.getEntryDateTime()
                .plusMinutes(setting.getLockMinutes())
                .isBefore(java.time.LocalDateTime.now())) {

            throw new RuntimeException("Entry is locked and cannot be edited");
        }
        Map<String, Object> workOrder = erpService.getWorkOrderById(request.getWorkOrderId());

        Double orderQty = ((Number) workOrder.get("order_qty_main")).doubleValue();
        Double completedQty = ((Number) workOrder.get("completed_qty_main")).doubleValue();

        Double pendingQty = orderQty - completedQty;

        if (request.getQtyCompletedMain() > pendingQty) {
            throw new RuntimeException("Quantity cannot exceed pending order quantity");
        }


        // 2️⃣ Update entry fields
        entry.setProductionStartDateTime(request.getProductionStartDateTime());
        entry.setProductionEndDateTime(request.getProductionEndDateTime());
        entry.setQtyCompletedMain(request.getQtyCompletedMain());
        entry.setQtyCompletedAlt(request.getQtyCompletedAlt());
        entry.setShiftId(request.getShiftId());
        entry.setMachineId(request.getMachineId());
        entry.setOperatorId(request.getOperatorId());
        entry.setWorkOrderId(request.getWorkOrderId());
        entry.setGrossWeight(request.getGrossWeight());
        entry.setBoxWeight(request.getBoxWeight());
        entry.setNetWeight(request.getGrossWeight() - request.getBoxWeight());
        entry.setPackingNo(request.getPackingNo());
        entry.setNoOfJoints(request.getNoOfJoints());
        entry.setItemSpecification(request.getItemSpecification());
        entry.setHelperId(request.getHelperId());
        // 3️⃣ Save updated entry
        ProductionEntry savedEntry = productionEntryRepository.save(entry);


        return savedEntry;
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ProductionEntry getById(@PathVariable Long id) {
        return productionEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found"));
    }

    @GetMapping("/myUnlock")
    @PreAuthorize("hasRole('USER')")
    public List<ProductionEntry> getMyUnlockedEntries() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        EntryLockSetting setting = lockRepo.findByFormName("ZIPPER_PRODUCTION")
                .orElseThrow(() -> new RuntimeException("Lock rule not found"));

        LocalDateTime now = LocalDateTime.now();

        return productionEntryRepository.findByUser(user)
                .stream()
                .filter(entry ->
                        entry.getEntryDateTime()
                                .plusMinutes(setting.getLockMinutes())
                                .isAfter(now)
                )
                .toList();
    }
}
