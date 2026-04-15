package com.ruoyi.system.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.BusMaintenance;
import com.ruoyi.system.service.IBusMaintenanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备维护记录Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/maintenance")
public class BusMaintenanceController extends BaseController
{
    @Autowired
    private IBusMaintenanceService busMaintenanceService;

    /**
     * 查询设备维护记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusMaintenance busMaintenance)
    {
        startPage();
        List<BusMaintenance> list = busMaintenanceService.selectBusMaintenanceList(busMaintenance);
        return getDataTable(list);
    }

    /**
     * 导出设备维护记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:export')")
    @Log(title = "设备维护记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusMaintenance busMaintenance)
    {
        List<BusMaintenance> list = busMaintenanceService.selectBusMaintenanceList(busMaintenance);
        ExcelUtil<BusMaintenance> util = new ExcelUtil<BusMaintenance>(BusMaintenance.class);
        util.exportExcel(response, list, "设备维护记录数据");
    }

    /**
     * 获取设备维护记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:query')")
    @GetMapping(value = "/{maintenanceId}")
    public AjaxResult getInfo(@PathVariable("maintenanceId") Long maintenanceId)
    {
        return success(busMaintenanceService.selectBusMaintenanceByMaintenanceId(maintenanceId));
    }

    /**
     * 新增设备维护记录
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:add')")
    @Log(title = "设备维护记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusMaintenance busMaintenance)
    {
        return toAjax(busMaintenanceService.insertBusMaintenance(busMaintenance));
    }

    /**
     * 修改设备维护记录
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:edit')")
    @Log(title = "设备维护记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusMaintenance busMaintenance)
    {
        return toAjax(busMaintenanceService.updateBusMaintenance(busMaintenance));
    }

    /**
     * 删除设备维护记录
     */
    @PreAuthorize("@ss.hasPermi('system:maintenance:remove')")
    @Log(title = "设备维护记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{maintenanceIds}")
    public AjaxResult remove(@PathVariable Long[] maintenanceIds)
    {
        return toAjax(busMaintenanceService.deleteBusMaintenanceByMaintenanceIds(maintenanceIds));
    }
}
