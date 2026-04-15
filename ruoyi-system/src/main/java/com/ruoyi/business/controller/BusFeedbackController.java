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
import com.ruoyi.system.domain.BusFeedback;
import com.ruoyi.system.service.IBusFeedbackService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户意见反馈Controller
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@RestController
@RequestMapping("/system/feedback")
public class BusFeedbackController extends BaseController
{
    @Autowired
    private IBusFeedbackService busFeedbackService;

    /**
     * 查询用户意见反馈列表
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusFeedback busFeedback)
    {
        startPage();
        List<BusFeedback> list = busFeedbackService.selectBusFeedbackList(busFeedback);
        return getDataTable(list);
    }

    /**
     * 导出用户意见反馈列表
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:export')")
    @Log(title = "用户意见反馈", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusFeedback busFeedback)
    {
        List<BusFeedback> list = busFeedbackService.selectBusFeedbackList(busFeedback);
        ExcelUtil<BusFeedback> util = new ExcelUtil<BusFeedback>(BusFeedback.class);
        util.exportExcel(response, list, "用户意见反馈数据");
    }

    /**
     * 获取用户意见反馈详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:query')")
    @GetMapping(value = "/{feedbackId}")
    public AjaxResult getInfo(@PathVariable("feedbackId") Long feedbackId)
    {
        return success(busFeedbackService.selectBusFeedbackByFeedbackId(feedbackId));
    }

    /**
     * 新增用户意见反馈
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:add')")
    @Log(title = "用户意见反馈", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusFeedback busFeedback)
    {
        return toAjax(busFeedbackService.insertBusFeedback(busFeedback));
    }

    /**
     * 修改用户意见反馈
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:edit')")
    @Log(title = "用户意见反馈", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusFeedback busFeedback)
    {
        return toAjax(busFeedbackService.updateBusFeedback(busFeedback));
    }

    /**
     * 删除用户意见反馈
     */
    @PreAuthorize("@ss.hasPermi('system:feedback:remove')")
    @Log(title = "用户意见反馈", businessType = BusinessType.DELETE)
	@DeleteMapping("/{feedbackIds}")
    public AjaxResult remove(@PathVariable Long[] feedbackIds)
    {
        return toAjax(busFeedbackService.deleteBusFeedbackByFeedbackIds(feedbackIds));
    }
}
