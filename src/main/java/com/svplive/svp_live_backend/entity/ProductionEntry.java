package com.svplive.svp_live_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "production_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductionEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entry_date_time")
    private LocalDateTime entryDateTime;

    @Column(name = "production_start_date_time")
    private LocalDateTime productionStartDateTime;

    @Column(name = "production_end_date_time")
    private LocalDateTime productionEndDateTime;

    @Column(name = "shift_id")
    private Long shiftId;

    @Column(name = "machine_id")
    private Long machineId;

    @Column(name = "operator_id")
    private Long operatorId;

    @Column(name = "work_order_id")
    private Long workOrderId;

    @Column(name = "qty_completed_main")
    private Double qtyCompletedMain;

    @Column(name = "qty_completed_alt")
    private Double qtyCompletedAlt;

    @Column(name = "gross_weight")
    private Double grossWeight;

    @Column(name = "box_weight")
    private Double boxWeight;

    @Column(name = "net_weight")
    private Double netWeight;

    @Column(name = "packing_no")
    private String packingNo;

    @Column(name = "no_of_joints")
    private Integer noOfJoints;

    @Column(name = "item_specification")
    private String itemSpecification;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "helper_id")
    private Long helperId;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.entryDateTime = LocalDateTime.now();
    }
}
