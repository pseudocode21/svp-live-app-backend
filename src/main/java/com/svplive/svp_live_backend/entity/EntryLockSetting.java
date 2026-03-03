package com.svplive.svp_live_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "entry_lock_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntryLockSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String formName;

    private Integer lockMinutes;
}
