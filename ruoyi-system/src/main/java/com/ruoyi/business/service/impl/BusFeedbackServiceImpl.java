package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusFeedbackMapper;
import com.ruoyi.system.domain.BusFeedback;
import com.ruoyi.system.service.IBusFeedbackService;

/**
 * 用户意见反馈Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusFeedbackServiceImpl implements IBusFeedbackService 
{
    @Autowired
    private BusFeedbackMapper busFeedbackMapper;

    /**
     * 查询用户意见反馈
     * 
     * @param feedbackId 用户意见反馈主键
     * @return 用户意见反馈
     */
    @Override
    public BusFeedback selectBusFeedbackByFeedbackId(Long feedbackId)
    {
        return busFeedbackMapper.selectBusFeedbackByFeedbackId(feedbackId);
    }

    /**
     * 查询用户意见反馈列表
     * 
     * @param busFeedback 用户意见反馈
     * @return 用户意见反馈
     */
    @Override
    public List<BusFeedback> selectBusFeedbackList(BusFeedback busFeedback)
    {
        return busFeedbackMapper.selectBusFeedbackList(busFeedback);
    }

    /**
     * 新增用户意见反馈
     * 
     * @param busFeedback 用户意见反馈
     * @return 结果
     */
    @Override
    public int insertBusFeedback(BusFeedback busFeedback)
    {
        busFeedback.setCreateTime(DateUtils.getNowDate());
        return busFeedbackMapper.insertBusFeedback(busFeedback);
    }

    /**
     * 修改用户意见反馈
     * 
     * @param busFeedback 用户意见反馈
     * @return 结果
     */
    @Override
    public int updateBusFeedback(BusFeedback busFeedback)
    {
        return busFeedbackMapper.updateBusFeedback(busFeedback);
    }

    /**
     * 批量删除用户意见反馈
     * 
     * @param feedbackIds 需要删除的用户意见反馈主键
     * @return 结果
     */
    @Override
    public int deleteBusFeedbackByFeedbackIds(Long[] feedbackIds)
    {
        return busFeedbackMapper.deleteBusFeedbackByFeedbackIds(feedbackIds);
    }

    /**
     * 删除用户意见反馈信息
     * 
     * @param feedbackId 用户意见反馈主键
     * @return 结果
     */
    @Override
    public int deleteBusFeedbackByFeedbackId(Long feedbackId)
    {
        return busFeedbackMapper.deleteBusFeedbackByFeedbackId(feedbackId);
    }
}
