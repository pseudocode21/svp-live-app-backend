package com.svplive.svp_live_backend.service;

import com.svplive.svp_live_backend.dto.EmployeeDto;
import com.svplive.svp_live_backend.dto.MachineDto;
import com.svplive.svp_live_backend.dto.ShiftDto;
import com.svplive.svp_live_backend.dto.WorkOrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ErpService {

    private final JdbcTemplate erpJdbcTemplate;

    public List<WorkOrderDto> getPendingWorkOrders() {

        String sql = """
        SELECT id,
               work_order_number,
               item_name,
               order_qty_main,
               (order_qty_main - completed_qty_main) AS pending_qty_main
        FROM erp_work_orders
        WHERE status = 'PENDING'
    """;

        return erpJdbcTemplate.query(sql, (rs, rowNum) ->
                new WorkOrderDto(
                        rs.getLong("id"),
                        rs.getString("work_order_number"),
                        rs.getString("item_name"),
                        rs.getDouble("order_qty_main"),
                        rs.getDouble("pending_qty_main")
                )
        );
    }

    public Map<String, Object> getWorkOrderById(Long id) {

        String sql = "SELECT * FROM erp_work_orders WHERE id = ?";
        return erpJdbcTemplate.queryForMap(sql, id);
    }

    public List<EmployeeDto> getEmployees() {

        String sql = """
        SELECT id, employee_name
        FROM erp_employees
        WHERE is_active = true
    """;

        return erpJdbcTemplate.query(sql, (rs, rowNum) ->
                new EmployeeDto(
                        rs.getLong("id"),
                        rs.getString("employee_name")
                )
        );
    }

    public List<MachineDto> getMachines() {

        String sql = """
        SELECT id, machine_number
        FROM erp_machines
        WHERE is_active = true
    """;

        return erpJdbcTemplate.query(sql, (rs, rowNum) ->
                new MachineDto(
                        rs.getLong("id"),
                        rs.getString("machine_number")
                )
        );
    }
    public List<ShiftDto> getShifts() {

        String sql = "SELECT id, shift_name FROM erp_shifts";

        return erpJdbcTemplate.query(sql, (rs, rowNum) ->
                new ShiftDto(
                        rs.getLong("id"),
                        rs.getString("shift_name")
                )
        );
    }
//    public void updateWorkOrderCompletion(Long workOrderId,
//                                          Double qtyMain,
//                                          Double qtyAlt) {
//
//        String updateSql = """
//        UPDATE erp_work_orders
//        SET completed_qty_main = completed_qty_main + ?,
//            completed_qty_alt = completed_qty_alt + ?
//        WHERE id = ?
//    """;
//
//        erpJdbcTemplate.update(updateSql, qtyMain, qtyAlt, workOrderId);
//
//        // Now check if completed >= order qty
//        String checkSql = "SELECT order_qty_main, completed_qty_main FROM erp_work_orders WHERE id = ?";
//
//        Map<String, Object> result = erpJdbcTemplate.queryForMap(checkSql, workOrderId);
//
//        Double orderQty = ((Number) result.get("order_qty_main")).doubleValue();
//        Double completedQty = ((Number) result.get("completed_qty_main")).doubleValue();
//
//        if (completedQty >= orderQty) {
//            String completeSql = "UPDATE erp_work_orders SET status = 'COMPLETED' WHERE id = ?";
//            erpJdbcTemplate.update(completeSql, workOrderId);
//        }
//    }
//    public void reverseWorkOrderCompletion(Long workOrderId,
//                                           Double qtyMain,
//                                           Double qtyAlt) {
//
//        String reverseSql = """
//        UPDATE erp_work_orders
//        SET completed_qty_main = completed_qty_main - ?,
//            completed_qty_alt = completed_qty_alt - ?
//        WHERE id = ?
//    """;
//
//        erpJdbcTemplate.update(reverseSql, qtyMain, qtyAlt, workOrderId);
//
//        // Reset status to PENDING if needed
//        String checkSql = "SELECT order_qty_main, completed_qty_main FROM erp_work_orders WHERE id = ?";
//        Map<String, Object> result = erpJdbcTemplate.queryForMap(checkSql, workOrderId);
//
//        Double orderQty = ((Number) result.get("order_qty_main")).doubleValue();
//        Double completedQty = ((Number) result.get("completed_qty_main")).doubleValue();
//
//        if (completedQty < orderQty) {
//            String pendingSql = "UPDATE erp_work_orders SET status = 'PENDING' WHERE id = ?";
//            erpJdbcTemplate.update(pendingSql, workOrderId);
//        }
//    }
}
