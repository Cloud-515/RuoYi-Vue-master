package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 充电桩设备对象 bus_device
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public class BusDevice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 设备ID */
    private Long deviceId;

    /** 设备序列号 */
    @Excel(name = "设备序列号")
    private String deviceSn;

    /** 设备名称 */
    @Excel(name = "设备名称")
    private String deviceName;

    /** 所属站场ID */
    @Excel(name = "所属站场ID")
    private Long stationId;

    /** 型号 */
    @Excel(name = "型号")
    private String deviceType;

    /** 额定功率(KW) */
    @Excel(name = "额定功率(KW)")
    private BigDecimal power;

    /** 状态（0空闲 1占用 2故障 3离线） */
    @Excel(name = "状态", readConverterExp = "0=空闲,1=占用,2=故障,3=离线")
    private String deviceStatus;

    /** 当前电压(V) */
    @Excel(name = "当前电压(V)")
    private BigDecimal voltage;

    /** 当前电流(A) */
    @Excel(name = "当前电流(A)")
    private BigDecimal current;

    public void setDeviceId(Long deviceId) 
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() 
    {
        return deviceId;
    }

    public void setDeviceSn(String deviceSn) 
    {
        this.deviceSn = deviceSn;
    }

    public String getDeviceSn() 
    {
        return deviceSn;
    }

    public void setDeviceName(String deviceName) 
    {
        this.deviceName = deviceName;
    }

    public String getDeviceName() 
    {
        return deviceName;
    }

    public void setStationId(Long stationId) 
    {
        this.stationId = stationId;
    }

    public Long getStationId() 
    {
        return stationId;
    }

    public void setDeviceType(String deviceType) 
    {
        this.deviceType = deviceType;
    }

    public String getDeviceType() 
    {
        return deviceType;
    }

    public void setPower(BigDecimal power) 
    {
        this.power = power;
    }

    public BigDecimal getPower() 
    {
        return power;
    }

    public void setDeviceStatus(String deviceStatus) 
    {
        this.deviceStatus = deviceStatus;
    }

    public String getDeviceStatus() 
    {
        return deviceStatus;
    }

    public void setVoltage(BigDecimal voltage) 
    {
        this.voltage = voltage;
    }

    public BigDecimal getVoltage() 
    {
        return voltage;
    }

    public void setCurrent(BigDecimal current) 
    {
        this.current = current;
    }

    public BigDecimal getCurrent() 
    {
        return current;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("deviceId", getDeviceId())
            .append("deviceSn", getDeviceSn())
            .append("deviceName", getDeviceName())
            .append("stationId", getStationId())
            .append("deviceType", getDeviceType())
            .append("power", getPower())
            .append("deviceStatus", getDeviceStatus())
            .append("voltage", getVoltage())
            .append("current", getCurrent())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
