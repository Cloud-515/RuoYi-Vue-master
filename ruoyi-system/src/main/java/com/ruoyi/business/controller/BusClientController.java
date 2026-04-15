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
import com.ruoyi.system.domain.BusClient;
import com.ruoyi.system.service.IBusClientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 合作企业客户Controller
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@RestController
@RequestMapping("/system/client")
public class BusClientController extends BaseController
{
    @Autowired
    private IBusClientService busClientService;

    /**
     * 查询合作企业客户列表
     */
    @PreAuthorize("@ss.hasPermi('system:client:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusClient busClient)
    {
        startPage();
        List<BusClient> list = busClientService.selectBusClientList(busClient);
        return getDataTable(list);
    }

    /**
     * 导出合作企业客户列表
     */
    @PreAuthorize("@ss.hasPermi('system:client:export')")
    @Log(title = "合作企业客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusClient busClient)
    {
        List<BusClient> list = busClientService.selectBusClientList(busClient);
        ExcelUtil<BusClient> util = new ExcelUtil<BusClient>(BusClient.class);
        util.exportExcel(response, list, "合作企业客户数据");
    }

    /**
     * 获取合作企业客户详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:client:query')")
    @GetMapping(value = "/{clientId}")
    public AjaxResult getInfo(@PathVariable("clientId") Long clientId)
    {
        return success(busClientService.selectBusClientByClientId(clientId));
    }

    /**
     * 新增合作企业客户
     */
    @PreAuthorize("@ss.hasPermi('system:client:add')")
    @Log(title = "合作企业客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusClient busClient)
    {
        return toAjax(busClientService.insertBusClient(busClient));
    }

    /**
     * 修改合作企业客户
     */
    @PreAuthorize("@ss.hasPermi('system:client:edit')")
    @Log(title = "合作企业客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusClient busClient)
    {
        return toAjax(busClientService.updateBusClient(busClient));
    }

    /**
     * 删除合作企业客户
     */
    @PreAuthorize("@ss.hasPermi('system:client:remove')")
    @Log(title = "合作企业客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{clientIds}")
    public AjaxResult remove(@PathVariable Long[] clientIds)
    {
        return toAjax(busClientService.deleteBusClientByClientIds(clientIds));
    }
}
