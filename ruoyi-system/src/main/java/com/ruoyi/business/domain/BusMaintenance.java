package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备维护记录对象 bus_maintenance
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public class BusMaintenance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long maintenanceId;

    /** 设备ID */
    @Excel(name = "设备ID")
    private Long deviceId;

    /** 类型（0巡检 1维修 2报废） */
    @Excel(name = "类型", readConverterExp = "0=巡检,1=维修,2=报废")
    private String maintenanceType;

    /** 维护人员 */
    @Excel(name = "维护人员")
    private String staffName;

    /** 维护费用 */
    @Excel(name = "维护费用")
    private BigDecimal cost;

    /** 维护结果 */
    @Excel(name = "维护结果")
    private String result;

    /** 维护日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "维护日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date maintenanceDate;

    public void setMaintenanceId(Long maintenanceId) 
    {
        this.maintenanceId = maintenanceId;
    }

    public Long getMaintenanceId() 
    {
        return maintenanceId;
    }

    public void setDeviceId(Long deviceId) 
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() 
    {
        return deviceId;
    }

    public void setMaintenanceType(String maintenanceType) 
    {
        this.maintenanceType = maintenanceType;
    }

    public String getMaintenanceType() 
    {
        return maintenanceType;
    }

    public void setStaffName(String staffName) 
    {
        this.staffName = staffName;
    }

    public String getStaffName() 
    {
        return staffName;
    }

    public void setCost(BigDecimal cost) 
    {
        this.cost = cost;
    }

    public BigDecimal getCost() 
    {
        return cost;
    }

    public void setResult(String result) 
    {
        this.result = result;
    }

    public String getResult() 
    {
        return result;
    }

    public void setMaintenanceDate(Date maintenanceDate) 
    {
        this.maintenanceDate = maintenanceDate;
    }

    public Date getMaintenanceDate() 
    {
        return maintenanceDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("maintenanceId", getMaintenanceId())
            .append("deviceId", getDeviceId())
            .append("maintenanceType", getMaintenanceType())
            .append("staffName", getStaffName())
            .append("cost", getCost())
            .append("result", getResult())
            .append("maintenanceDate", getMaintenanceDate())
            .toString();
    }
}
