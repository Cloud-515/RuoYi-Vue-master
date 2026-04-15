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
import com.ruoyi.system.domain.BusPointsLog;
import com.ruoyi.system.service.IBusPointsLogService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 积分流水Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/log")
public class BusPointsLogController extends BaseController
{
    @Autowired
    private IBusPointsLogService busPointsLogService;

    /**
     * 查询积分流水列表
     */
    @PreAuthorize("@ss.hasPermi('system:log:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusPointsLog busPointsLog)
    {
        startPage();
        List<BusPointsLog> list = busPointsLogService.selectBusPointsLogList(busPointsLog);
        return getDataTable(list);
    }

    /**
     * 导出积分流水列表
     */
    @PreAuthorize("@ss.hasPermi('system:log:export')")
    @Log(title = "积分流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusPointsLog busPointsLog)
    {
        List<BusPointsLog> list = busPointsLogService.selectBusPointsLogList(busPointsLog);
        ExcelUtil<BusPointsLog> util = new ExcelUtil<BusPointsLog>(BusPointsLog.class);
        util.exportExcel(response, list, "积分流水数据");
    }

    /**
     * 获取积分流水详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:log:query')")
    @GetMapping(value = "/{logId}")
    public AjaxResult getInfo(@PathVariable("logId") Long logId)
    {
        return success(busPointsLogService.selectBusPointsLogByLogId(logId));
    }

    /**
     * 新增积分流水
     */
    @PreAuthorize("@ss.hasPermi('system:log:add')")
    @Log(title = "积分流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusPointsLog busPointsLog)
    {
        return toAjax(busPointsLogService.insertBusPointsLog(busPointsLog));
    }

    /**
     * 修改积分流水
     */
    @PreAuthorize("@ss.hasPermi('system:log:edit')")
    @Log(title = "积分流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusPointsLog busPointsLog)
    {
        return toAjax(busPointsLogService.updateBusPointsLog(busPointsLog));
    }

    /**
     * 删除积分流水
     */
    @PreAuthorize("@ss.hasPermi('system:log:remove')")
    @Log(title = "积分流水", businessType = BusinessType.DELETE)
	@DeleteMapping("/{logIds}")
    public AjaxResult remove(@PathVariable Long[] logIds)
    {
        return toAjax(busPointsLogService.deleteBusPointsLogByLogIds(logIds));
    }
}
