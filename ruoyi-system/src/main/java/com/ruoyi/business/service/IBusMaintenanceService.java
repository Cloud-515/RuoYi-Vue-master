package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusMaintenance;

/**
 * 设备维护记录Service接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface IBusMaintenanceService 
{
    /**
     * 查询设备维护记录
     * 
     * @param maintenanceId 设备维护记录主键
     * @return 设备维护记录
     */
    public BusMaintenance selectBusMaintenanceByMaintenanceId(Long maintenanceId);

    /**
     * 查询设备维护记录列表
     * 
     * @param busMaintenance 设备维护记录
     * @return 设备维护记录集合
     */
    public List<BusMaintenance> selectBusMaintenanceList(BusMaintenance busMaintenance);

    /**
     * 新增设备维护记录
     * 
     * @param busMaintenance 设备维护记录
     * @return 结果
     */
    public int insertBusMaintenance(BusMaintenance busMaintenance);

    /**
     * 修改设备维护记录
     * 
     * @param busMaintenance 设备维护记录
     * @return 结果
     */
    public int updateBusMaintenance(BusMaintenance busMaintenance);

    /**
     * 批量删除设备维护记录
     * 
     * @param maintenanceIds 需要删除的设备维护记录主键集合
     * @return 结果
     */
    public int deleteBusMaintenanceByMaintenanceIds(Long[] maintenanceIds);

    /**
     * 删除设备维护记录信息
     * 
     * @param maintenanceId 设备维护记录主键
     * @return 结果
     */
    public int deleteBusMaintenanceByMaintenanceId(Long maintenanceId);
}
