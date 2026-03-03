package com.svplive.svp_live_backend.repository;

import com.svplive.svp_live_backend.entity.ProductionEntry;
import com.svplive.svp_live_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface ProductionEntryRepository extends JpaRepository<ProductionEntry, Long> {

    List<ProductionEntry> findByUser(User user);

    @Query("SELECT COUNT(p) FROM ProductionEntry p WHERE p.user = :user")
    Long countByUser(com.svplive.svp_live_backend.entity.User user);

    @Query("SELECT COUNT(p) FROM ProductionEntry p WHERE p.user = :user AND p.entryDateTime >= :startOfDay")
    Long countTodayByUser(com.svplive.svp_live_backend.entity.User user, LocalDateTime startOfDay);

    @Query("SELECT COALESCE(SUM(p.qtyCompletedMain),0) FROM ProductionEntry p WHERE p.user = :user")
    Double sumQtyByUser(com.svplive.svp_live_backend.entity.User user);

    @Query("SELECT COALESCE(SUM(p.qtyCompletedMain),0) FROM ProductionEntry p WHERE p.user = :user AND p.entryDateTime >= :startOfDay")
    Double sumTodayQtyByUser(com.svplive.svp_live_backend.entity.User user, LocalDateTime startOfDay);

    @Query("SELECT COUNT(p) FROM ProductionEntry p")
    Long countAllEntries();

    @Query("SELECT COUNT(p) FROM ProductionEntry p WHERE p.entryDateTime >= :startOfDay")
    Long countTodayAllEntries(LocalDateTime startOfDay);

    @Query("SELECT COALESCE(SUM(p.qtyCompletedMain),0) FROM ProductionEntry p")
    Double sumAllQty();

    @Query("SELECT COALESCE(SUM(p.qtyCompletedMain),0) FROM ProductionEntry p WHERE p.entryDateTime >= :startOfDay")
    Double sumTodayAllQty(LocalDateTime startOfDay);
}
