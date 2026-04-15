package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户意见反馈对象 bus_feedback
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public class BusFeedback extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 反馈ID */
    private Long feedbackId;

    /** 反馈人ID */
    @Excel(name = "反馈人ID")
    private Long memberId;

    /** 反馈内容 */
    @Excel(name = "反馈内容")
    private String content;

    /** 工单回复 */
    @Excel(name = "工单回复")
    private String replyContent;

    /** 状态（0待处理 1已处理） */
    @Excel(name = "状态", readConverterExp = "0=待处理,1=已处理")
    private String status;

    public void setFeedbackId(Long feedbackId) 
    {
        this.feedbackId = feedbackId;
    }

    public Long getFeedbackId() 
    {
        return feedbackId;
    }

    public void setMemberId(Long memberId) 
    {
        this.memberId = memberId;
    }

    public Long getMemberId() 
    {
        return memberId;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setReplyContent(String replyContent) 
    {
        this.replyContent = replyContent;
    }

    public String getReplyContent() 
    {
        return replyContent;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("feedbackId", getFeedbackId())
            .append("memberId", getMemberId())
            .append("content", getContent())
            .append("replyContent", getReplyContent())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
