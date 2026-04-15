package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 积分流水对象 bus_points_log
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public class BusPointsLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 日志ID */
    private Long logId;

    /** 会员ID */
    @Excel(name = "会员ID")
    private Long memberId;

    /** 类型（0增加 1消耗） */
    @Excel(name = "类型", readConverterExp = "0=增加,1=消耗")
    private String changeType;

    /** 变动分值 */
    @Excel(name = "变动分值")
    private Long points;

    /** 原因（如充电奖励、兑换商品） */
    @Excel(name = "原因", readConverterExp = "如=充电奖励、兑换商品")
    private String reason;

    public void setLogId(Long logId) 
    {
        this.logId = logId;
    }

    public Long getLogId() 
    {
        return logId;
    }

    public void setMemberId(Long memberId) 
    {
        this.memberId = memberId;
    }

    public Long getMemberId() 
    {
        return memberId;
    }

    public void setChangeType(String changeType) 
    {
        this.changeType = changeType;
    }

    public String getChangeType() 
    {
        return changeType;
    }

    public void setPoints(Long points) 
    {
        this.points = points;
    }

    public Long getPoints() 
    {
        return points;
    }

    public void setReason(String reason) 
    {
        this.reason = reason;
    }

    public String getReason() 
    {
        return reason;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("logId", getLogId())
            .append("memberId", getMemberId())
            .append("changeType", getChangeType())
            .append("points", getPoints())
            .append("reason", getReason())
            .append("createTime", getCreateTime())
            .toString();
    }
}
