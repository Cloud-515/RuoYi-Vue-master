package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 智能调度策略对象 bus_strategy
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public class BusStrategy extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 策略ID */
    private Long strategyId;

    /** 策略名称 */
    @Excel(name = "策略名称")
    private String strategyName;

    /** 低谷电价 */
    @Excel(name = "低谷电价")
    private BigDecimal valleyPrice;

    /** 高峰电价 */
    @Excel(name = "高峰电价")
    private BigDecimal peakPrice;

    /** 推荐半径(km) */
    @Excel(name = "推荐半径(km)")
    private Long recommendRange;

    /** 是否激活（0是 1否） */
    @Excel(name = "是否激活", readConverterExp = "0=是,1=否")
    private String isActive;

    public void setStrategyId(Long strategyId) 
    {
        this.strategyId = strategyId;
    }

    public Long getStrategyId() 
    {
        return strategyId;
    }

    public void setStrategyName(String strategyName) 
    {
        this.strategyName = strategyName;
    }

    public String getStrategyName() 
    {
        return strategyName;
    }

    public void setValleyPrice(BigDecimal valleyPrice) 
    {
        this.valleyPrice = valleyPrice;
    }

    public BigDecimal getValleyPrice() 
    {
        return valleyPrice;
    }

    public void setPeakPrice(BigDecimal peakPrice) 
    {
        this.peakPrice = peakPrice;
    }

    public BigDecimal getPeakPrice() 
    {
        return peakPrice;
    }

    public void setRecommendRange(Long recommendRange) 
    {
        this.recommendRange = recommendRange;
    }

    public Long getRecommendRange() 
    {
        return recommendRange;
    }

    public void setIsActive(String isActive) 
    {
        this.isActive = isActive;
    }

    public String getIsActive() 
    {
        return isActive;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("strategyId", getStrategyId())
            .append("strategyName", getStrategyName())
            .append("valleyPrice", getValleyPrice())
            .append("peakPrice", getPeakPrice())
            .append("recommendRange", getRecommendRange())
            .append("isActive", getIsActive())
            .append("remark", getRemark())
            .toString();
    }
}
