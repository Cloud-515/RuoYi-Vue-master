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
import com.ruoyi.system.domain.BusOperator;
import com.ruoyi.system.service.IBusOperatorService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 运营商管理Controller
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@RestController
@RequestMapping("/system/operator")
public class BusOperatorController extends BaseController
{
    @Autowired
    private IBusOperatorService busOperatorService;

    /**
     * 查询运营商管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:operator:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusOperator busOperator)
    {
        startPage();
        List<BusOperator> list = busOperatorService.selectBusOperatorList(busOperator);
        return getDataTable(list);
    }

    /**
     * 导出运营商管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:operator:export')")
    @Log(title = "运营商管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusOperator busOperator)
    {
        List<BusOperator> list = busOperatorService.selectBusOperatorList(busOperator);
        ExcelUtil<BusOperator> util = new ExcelUtil<BusOperator>(BusOperator.class);
        util.exportExcel(response, list, "运营商管理数据");
    }

    /**
     * 获取运营商管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:operator:query')")
    @GetMapping(value = "/{operatorId}")
    public AjaxResult getInfo(@PathVariable("operatorId") Long operatorId)
    {
        return success(busOperatorService.selectBusOperatorByOperatorId(operatorId));
    }

    /**
     * 新增运营商管理
     */
    @PreAuthorize("@ss.hasPermi('system:operator:add')")
    @Log(title = "运营商管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusOperator busOperator)
    {
        return toAjax(busOperatorService.insertBusOperator(busOperator));
    }

    /**
     * 修改运营商管理
     */
    @PreAuthorize("@ss.hasPermi('system:operator:edit')")
    @Log(title = "运营商管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusOperator busOperator)
    {
        return toAjax(busOperatorService.updateBusOperator(busOperator));
    }

    /**
     * 删除运营商管理
     */
    @PreAuthorize("@ss.hasPermi('system:operator:remove')")
    @Log(title = "运营商管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{operatorIds}")
    public AjaxResult remove(@PathVariable Long[] operatorIds)
    {
        return toAjax(busOperatorService.deleteBusOperatorByOperatorIds(operatorIds));
    }
}
