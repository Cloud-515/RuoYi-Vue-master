package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusMaintenanceMapper;
import com.ruoyi.system.domain.BusMaintenance;
import com.ruoyi.system.service.IBusMaintenanceService;

/**
 * 设备维护记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusMaintenanceServiceImpl implements IBusMaintenanceService 
{
    @Autowired
    private BusMaintenanceMapper busMaintenanceMapper;

    /**
     * 查询设备维护记录
     * 
     * @param maintenanceId 设备维护记录主键
     * @return 设备维护记录
     */
    @Override
    public BusMaintenance selectBusMaintenanceByMaintenanceId(Long maintenanceId)
    {
        return busMaintenanceMapper.selectBusMaintenanceByMaintenanceId(maintenanceId);
    }

    /**
     * 查询设备维护记录列表
     * 
     * @param busMaintenance 设备维护记录
     * @return 设备维护记录
     */
    @Override
    public List<BusMaintenance> selectBusMaintenanceList(BusMaintenance busMaintenance)
    {
        return busMaintenanceMapper.selectBusMaintenanceList(busMaintenance);
    }

    /**
     * 新增设备维护记录
     * 
     * @param busMaintenance 设备维护记录
     * @return 结果
     */
    @Override
    public int insertBusMaintenance(BusMaintenance busMaintenance)
    {
        return busMaintenanceMapper.insertBusMaintenance(busMaintenance);
    }

    /**
     * 修改设备维护记录
     * 
     * @param busMaintenance 设备维护记录
     * @return 结果
     */
    @Override
    public int updateBusMaintenance(BusMaintenance busMaintenance)
    {
        return busMaintenanceMapper.updateBusMaintenance(busMaintenance);
    }

    /**
     * 批量删除设备维护记录
     * 
     * @param maintenanceIds 需要删除的设备维护记录主键
     * @return 结果
     */
    @Override
    public int deleteBusMaintenanceByMaintenanceIds(Long[] maintenanceIds)
    {
        return busMaintenanceMapper.deleteBusMaintenanceByMaintenanceIds(maintenanceIds);
    }

    /**
     * 删除设备维护记录信息
     * 
     * @param maintenanceId 设备维护记录主键
     * @return 结果
     */
    @Override
    public int deleteBusMaintenanceByMaintenanceId(Long maintenanceId)
    {
        return busMaintenanceMapper.deleteBusMaintenanceByMaintenanceId(maintenanceId);
    }
}
