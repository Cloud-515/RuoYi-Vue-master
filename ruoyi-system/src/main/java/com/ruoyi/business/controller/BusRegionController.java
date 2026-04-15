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
import com.ruoyi.system.domain.BusRegion;
import com.ruoyi.system.service.IBusRegionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 城市区域配置Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/region")
public class BusRegionController extends BaseController
{
    @Autowired
    private IBusRegionService busRegionService;

    /**
     * 查询城市区域配置列表
     */
    @PreAuthorize("@ss.hasPermi('system:region:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusRegion busRegion)
    {
        startPage();
        List<BusRegion> list = busRegionService.selectBusRegionList(busRegion);
        return getDataTable(list);
    }

    /**
     * 导出城市区域配置列表
     */
    @PreAuthorize("@ss.hasPermi('system:region:export')")
    @Log(title = "城市区域配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusRegion busRegion)
    {
        List<BusRegion> list = busRegionService.selectBusRegionList(busRegion);
        ExcelUtil<BusRegion> util = new ExcelUtil<BusRegion>(BusRegion.class);
        util.exportExcel(response, list, "城市区域配置数据");
    }

    /**
     * 获取城市区域配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:region:query')")
    @GetMapping(value = "/{regionId}")
    public AjaxResult getInfo(@PathVariable("regionId") Long regionId)
    {
        return success(busRegionService.selectBusRegionByRegionId(regionId));
    }

    /**
     * 新增城市区域配置
     */
    @PreAuthorize("@ss.hasPermi('system:region:add')")
    @Log(title = "城市区域配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusRegion busRegion)
    {
        return toAjax(busRegionService.insertBusRegion(busRegion));
    }

    /**
     * 修改城市区域配置
     */
    @PreAuthorize("@ss.hasPermi('system:region:edit')")
    @Log(title = "城市区域配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusRegion busRegion)
    {
        return toAjax(busRegionService.updateBusRegion(busRegion));
    }

    /**
     * 删除城市区域配置
     */
    @PreAuthorize("@ss.hasPermi('system:region:remove')")
    @Log(title = "城市区域配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{regionIds}")
    public AjaxResult remove(@PathVariable Long[] regionIds)
    {
        return toAjax(busRegionService.deleteBusRegionByRegionIds(regionIds));
    }
}
