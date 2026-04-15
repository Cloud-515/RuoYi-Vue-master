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
import com.ruoyi.system.domain.BusStrategy;
import com.ruoyi.system.service.IBusStrategyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 智能调度策略Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/strategy")
public class BusStrategyController extends BaseController
{
    @Autowired
    private IBusStrategyService busStrategyService;

    /**
     * 查询智能调度策略列表
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusStrategy busStrategy)
    {
        startPage();
        List<BusStrategy> list = busStrategyService.selectBusStrategyList(busStrategy);
        return getDataTable(list);
    }

    /**
     * 导出智能调度策略列表
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:export')")
    @Log(title = "智能调度策略", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusStrategy busStrategy)
    {
        List<BusStrategy> list = busStrategyService.selectBusStrategyList(busStrategy);
        ExcelUtil<BusStrategy> util = new ExcelUtil<BusStrategy>(BusStrategy.class);
        util.exportExcel(response, list, "智能调度策略数据");
    }

    /**
     * 获取智能调度策略详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:query')")
    @GetMapping(value = "/{strategyId}")
    public AjaxResult getInfo(@PathVariable("strategyId") Long strategyId)
    {
        return success(busStrategyService.selectBusStrategyByStrategyId(strategyId));
    }

    /**
     * 新增智能调度策略
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:add')")
    @Log(title = "智能调度策略", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusStrategy busStrategy)
    {
        return toAjax(busStrategyService.insertBusStrategy(busStrategy));
    }

    /**
     * 修改智能调度策略
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:edit')")
    @Log(title = "智能调度策略", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusStrategy busStrategy)
    {
        return toAjax(busStrategyService.updateBusStrategy(busStrategy));
    }

    /**
     * 删除智能调度策略
     */
    @PreAuthorize("@ss.hasPermi('system:strategy:remove')")
    @Log(title = "智能调度策略", businessType = BusinessType.DELETE)
	@DeleteMapping("/{strategyIds}")
    public AjaxResult remove(@PathVariable Long[] strategyIds)
    {
        return toAjax(busStrategyService.deleteBusStrategyByStrategyIds(strategyIds));
    }
}
