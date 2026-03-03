package com.svplive.svp_live_backend.repository;

import com.svplive.svp_live_backend.entity.EntryLockSetting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EntryLockSettingRepository extends JpaRepository<EntryLockSetting, Long> {

    Optional<EntryLockSetting> findByFormName(String formName);
}
