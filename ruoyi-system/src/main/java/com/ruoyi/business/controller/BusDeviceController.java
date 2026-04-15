package com.ruoyi.system.controller;

import java.util.List;
import java.util.Map;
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
import com.ruoyi.system.domain.BusDevice;
import com.ruoyi.system.service.IBusDeviceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 充电桩设备Controller
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@RestController
@RequestMapping("/system/device")
public class BusDeviceController extends BaseController
{
    @Autowired
    private IBusDeviceService busDeviceService;

    /**
     * 查询充电桩设备列表
     */
    @PreAuthorize("@ss.hasPermi('system:device:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusDevice busDevice)
    {
        startPage();
        List<BusDevice> list = busDeviceService.selectBusDeviceList(busDevice);
        return getDataTable(list);
    }

    /**
     * 导出充电桩设备列表
     */
    @PreAuthorize("@ss.hasPermi('system:device:export')")
    @Log(title = "充电桩设备", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusDevice busDevice)
    {
        List<BusDevice> list = busDeviceService.selectBusDeviceList(busDevice);
        ExcelUtil<BusDevice> util = new ExcelUtil<BusDevice>(BusDevice.class);
        util.exportExcel(response, list, "充电桩设备数据");
    }

    /**
     * 获取充电桩设备详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:device:query')")
    @GetMapping(value = "/{deviceId}")
    public AjaxResult getInfo(@PathVariable("deviceId") Long deviceId)
    {
        return success(busDeviceService.selectBusDeviceByDeviceId(deviceId));
    }

    /**
     * 新增充电桩设备
     */
    @PreAuthorize("@ss.hasPermi('system:device:add')")
    @Log(title = "充电桩设备", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusDevice busDevice)
    {
        return toAjax(busDeviceService.insertBusDevice(busDevice));
    }

    /**
     * 修改充电桩设备
     */
    @PreAuthorize("@ss.hasPermi('system:device:edit')")
    @Log(title = "充电桩设备", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusDevice busDevice)
    {
        return toAjax(busDeviceService.updateBusDevice(busDevice));
    }

    /**
     * 删除充电桩设备
     */
    @PreAuthorize("@ss.hasPermi('system:device:remove')")
    @Log(title = "充电桩设备", businessType = BusinessType.DELETE)
	@DeleteMapping("/{deviceIds}")
    public AjaxResult remove(@PathVariable Long[] deviceIds)
    {
        return toAjax(busDeviceService.deleteBusDeviceByDeviceIds(deviceIds));
    }

    /**
     * 统计不同状态设备数量
     */
    @PreAuthorize("@ss.hasPermi('system:device:list')")
    @GetMapping("/statusCount")
    public AjaxResult statusCount()
    {
        List<Map<String, Object>> statusCountList = busDeviceService.selectDeviceStatusCount();
        return AjaxResult.success(statusCountList);
    }
}
