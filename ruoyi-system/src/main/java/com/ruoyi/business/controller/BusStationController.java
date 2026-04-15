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
import com.ruoyi.system.domain.BusStation;
import com.ruoyi.system.service.IBusStationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 充电站场Controller
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@RestController
@RequestMapping("/system/station")
public class BusStationController extends BaseController
{
    @Autowired
    private IBusStationService busStationService;

    /**
     * 查询充电站场列表
     */
    @PreAuthorize("@ss.hasPermi('system:station:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusStation busStation)
    {
        startPage();
        List<BusStation> list = busStationService.selectBusStationList(busStation);
        return getDataTable(list);
    }

    /**
     * 导出充电站场列表
     */
    @PreAuthorize("@ss.hasPermi('system:station:export')")
    @Log(title = "充电站场", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusStation busStation)
    {
        List<BusStation> list = busStationService.selectBusStationList(busStation);
        ExcelUtil<BusStation> util = new ExcelUtil<BusStation>(BusStation.class);
        util.exportExcel(response, list, "充电站场数据");
    }

    /**
     * 获取充电站场详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:station:query')")
    @GetMapping(value = "/{stationId}")
    public AjaxResult getInfo(@PathVariable("stationId") Long stationId)
    {
        return success(busStationService.selectBusStationByStationId(stationId));
    }

    /**
     * 新增充电站场
     */
    @PreAuthorize("@ss.hasPermi('system:station:add')")
    @Log(title = "充电站场", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusStation busStation)
    {
        return toAjax(busStationService.insertBusStation(busStation));
    }

    /**
     * 修改充电站场
     */
    @PreAuthorize("@ss.hasPermi('system:station:edit')")
    @Log(title = "充电站场", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusStation busStation)
    {
        return toAjax(busStationService.updateBusStation(busStation));
    }

    /**
     * 删除充电站场
     */
    @PreAuthorize("@ss.hasPermi('system:station:remove')")
    @Log(title = "充电站场", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stationIds}")
    public AjaxResult remove(@PathVariable Long[] stationIds)
    {
        return toAjax(busStationService.deleteBusStationByStationIds(stationIds));
    }
}
