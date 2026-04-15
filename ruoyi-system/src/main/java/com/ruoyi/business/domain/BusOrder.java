package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 充电订单流水对象 bus_order
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public class BusOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long orderId;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String orderSn;

    /** 会员ID */
    @Excel(name = "会员ID")
    private Long memberId;

    /** 设备ID */
    @Excel(name = "设备ID")
    private Long deviceId;

    /** 开始充电时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始充电时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /** 结束充电时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束充电时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /** 充电时长(分钟) */
    @Excel(name = "充电时长(分钟)")
    private Long duration;

    /** 消耗电量(度) */
    @Excel(name = "消耗电量(度)")
    private BigDecimal totalPower;

    /** 总金额 */
    @Excel(name = "总金额")
    private BigDecimal totalMoney;

    /** 支付状态（0未支付 1已支付 2退款） */
    @Excel(name = "支付状态", readConverterExp = "0=未支付,1=已支付,2=退款")
    private String payStatus;

    /** 区块链存证哈希 */
    @Excel(name = "区块链存证哈希")
    private String chainHash;

    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }

    public void setOrderSn(String orderSn) 
    {
        this.orderSn = orderSn;
    }

    public String getOrderSn() 
    {
        return orderSn;
    }

    public void setMemberId(Long memberId) 
    {
        this.memberId = memberId;
    }

    public Long getMemberId() 
    {
        return memberId;
    }

    public void setDeviceId(Long deviceId) 
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() 
    {
        return deviceId;
    }

    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }

    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }

    public void setDuration(Long duration) 
    {
        this.duration = duration;
    }

    public Long getDuration() 
    {
        return duration;
    }

    public void setTotalPower(BigDecimal totalPower) 
    {
        this.totalPower = totalPower;
    }

    public BigDecimal getTotalPower() 
    {
        return totalPower;
    }

    public void setTotalMoney(BigDecimal totalMoney) 
    {
        this.totalMoney = totalMoney;
    }

    public BigDecimal getTotalMoney() 
    {
        return totalMoney;
    }

    public void setPayStatus(String payStatus) 
    {
        this.payStatus = payStatus;
    }

    public String getPayStatus() 
    {
        return payStatus;
    }

    public void setChainHash(String chainHash) 
    {
        this.chainHash = chainHash;
    }

    public String getChainHash() 
    {
        return chainHash;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("orderId", getOrderId())
            .append("orderSn", getOrderSn())
            .append("memberId", getMemberId())
            .append("deviceId", getDeviceId())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("duration", getDuration())
            .append("totalPower", getTotalPower())
            .append("totalMoney", getTotalMoney())
            .append("payStatus", getPayStatus())
            .append("chainHash", getChainHash())
            .append("createTime", getCreateTime())
            .toString();
    }
}
