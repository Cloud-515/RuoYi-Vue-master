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
import com.ruoyi.system.domain.BusOrder;
import com.ruoyi.system.service.IBusOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 充电订单流水Controller
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@RestController
@RequestMapping("/system/order")
public class BusOrderController extends BaseController
{
    @Autowired
    private IBusOrderService busOrderService;

    /**
     * 查询充电订单流水列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusOrder busOrder)
    {
        startPage();
        List<BusOrder> list = busOrderService.selectBusOrderList(busOrder);
        return getDataTable(list);
    }

    /**
     * 导出充电订单流水列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:export')")
    @Log(title = "充电订单流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusOrder busOrder)
    {
        List<BusOrder> list = busOrderService.selectBusOrderList(busOrder);
        ExcelUtil<BusOrder> util = new ExcelUtil<BusOrder>(BusOrder.class);
        util.exportExcel(response, list, "充电订单流水数据");
    }

    /**
     * 获取充电订单流水详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:order:query')")
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") Long orderId)
    {
        return success(busOrderService.selectBusOrderByOrderId(orderId));
    }

    /**
     * 新增充电订单流水
     */
    @PreAuthorize("@ss.hasPermi('system:order:add')")
    @Log(title = "充电订单流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusOrder busOrder)
    {
        return toAjax(busOrderService.insertBusOrder(busOrder));
    }

    /**
     * 修改充电订单流水
     */
    @PreAuthorize("@ss.hasPermi('system:order:edit')")
    @Log(title = "充电订单流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusOrder busOrder)
    {
        return toAjax(busOrderService.updateBusOrder(busOrder));
    }

    /**
     * 删除充电订单流水
     */
    @PreAuthorize("@ss.hasPermi('system:order:remove')")
    @Log(title = "充电订单流水", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        return toAjax(busOrderService.deleteBusOrderByOrderIds(orderIds));
    }

    /**
     * 统计最近7天每天订单总收入
     */
    @PreAuthorize("@ss.hasPermi('system:order:list')")
    @GetMapping("/statistics")
    public AjaxResult statistics()
    {
        List<Map<String, Object>> statistics = busOrderService.selectOrderStatisticsLast7Days();
        return AjaxResult.success(statistics);
    }
}
