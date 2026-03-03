package com.svplive.svp_live_backend.controller;

import com.svplive.svp_live_backend.dto.DashboardResponse;
import com.svplive.svp_live_backend.entity.User;
import com.svplive.svp_live_backend.repository.ProductionEntryRepository;
import com.svplive.svp_live_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final ProductionEntryRepository productionEntryRepository;
    private final UserRepository userRepository;

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public DashboardResponse userDashboard() {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();

        return DashboardResponse.builder()
                .totalEntries(productionEntryRepository.countByUser(user))
                .todayEntries(productionEntryRepository.countTodayByUser(user, startOfDay))
                .totalQtyProduced(productionEntryRepository.sumQtyByUser(user))
                .todayQtyProduced(productionEntryRepository.sumTodayQtyByUser(user, startOfDay))
                .build();
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardResponse adminDashboard() {

        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();

        return DashboardResponse.builder()
                .totalEntries(productionEntryRepository.countAllEntries())
                .todayEntries(productionEntryRepository.countTodayAllEntries(startOfDay))
                .totalQtyProduced(productionEntryRepository.sumAllQty())
                .todayQtyProduced(productionEntryRepository.sumTodayAllQty(startOfDay))
                .build();
    }
}