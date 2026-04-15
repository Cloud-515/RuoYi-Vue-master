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
import com.ruoyi.system.domain.BusSupplier;
import com.ruoyi.system.service.IBusSupplierService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备供应商管理Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/supplier")
public class BusSupplierController extends BaseController
{
    @Autowired
    private IBusSupplierService busSupplierService;

    /**
     * 查询设备供应商管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusSupplier busSupplier)
    {
        startPage();
        List<BusSupplier> list = busSupplierService.selectBusSupplierList(busSupplier);
        return getDataTable(list);
    }

    /**
     * 导出设备供应商管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:export')")
    @Log(title = "设备供应商管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusSupplier busSupplier)
    {
        List<BusSupplier> list = busSupplierService.selectBusSupplierList(busSupplier);
        ExcelUtil<BusSupplier> util = new ExcelUtil<BusSupplier>(BusSupplier.class);
        util.exportExcel(response, list, "设备供应商管理数据");
    }

    /**
     * 获取设备供应商管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:query')")
    @GetMapping(value = "/{supplierId}")
    public AjaxResult getInfo(@PathVariable("supplierId") Long supplierId)
    {
        return success(busSupplierService.selectBusSupplierBySupplierId(supplierId));
    }

    /**
     * 新增设备供应商管理
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:add')")
    @Log(title = "设备供应商管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusSupplier busSupplier)
    {
        return toAjax(busSupplierService.insertBusSupplier(busSupplier));
    }

    /**
     * 修改设备供应商管理
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:edit')")
    @Log(title = "设备供应商管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusSupplier busSupplier)
    {
        return toAjax(busSupplierService.updateBusSupplier(busSupplier));
    }

    /**
     * 删除设备供应商管理
     */
    @PreAuthorize("@ss.hasPermi('system:supplier:remove')")
    @Log(title = "设备供应商管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{supplierIds}")
    public AjaxResult remove(@PathVariable Long[] supplierIds)
    {
        return toAjax(busSupplierService.deleteBusSupplierBySupplierIds(supplierIds));
    }
}
