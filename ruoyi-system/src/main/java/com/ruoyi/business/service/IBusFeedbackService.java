package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusFeedback;

/**
 * 用户意见反馈Service接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface IBusFeedbackService 
{
    /**
     * 查询用户意见反馈
     * 
     * @param feedbackId 用户意见反馈主键
     * @return 用户意见反馈
     */
    public BusFeedback selectBusFeedbackByFeedbackId(Long feedbackId);

    /**
     * 查询用户意见反馈列表
     * 
     * @param busFeedback 用户意见反馈
     * @return 用户意见反馈集合
     */
    public List<BusFeedback> selectBusFeedbackList(BusFeedback busFeedback);

    /**
     * 新增用户意见反馈
     * 
     * @param busFeedback 用户意见反馈
     * @return 结果
     */
    public int insertBusFeedback(BusFeedback busFeedback);

    /**
     * 修改用户意见反馈
     * 
     * @param busFeedback 用户意见反馈
     * @return 结果
     */
    public int updateBusFeedback(BusFeedback busFeedback);

    /**
     * 批量删除用户意见反馈
     * 
     * @param feedbackIds 需要删除的用户意见反馈主键集合
     * @return 结果
     */
    public int deleteBusFeedbackByFeedbackIds(Long[] feedbackIds);

    /**
     * 删除用户意见反馈信息
     * 
     * @param feedbackId 用户意见反馈主键
     * @return 结果
     */
    public int deleteBusFeedbackByFeedbackId(Long feedbackId);
}
