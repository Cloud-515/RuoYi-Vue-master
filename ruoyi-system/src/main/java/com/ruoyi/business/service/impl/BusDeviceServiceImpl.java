package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusDeviceMapper;
import com.ruoyi.system.domain.BusDevice;
import com.ruoyi.system.service.IBusDeviceService;

/**
 * 充电桩设备Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusDeviceServiceImpl implements IBusDeviceService 
{
    @Autowired
    private BusDeviceMapper busDeviceMapper;

    /**
     * 查询充电桩设备
     * 
     * @param deviceId 充电桩设备主键
     * @return 充电桩设备
     */
    @Override
    public BusDevice selectBusDeviceByDeviceId(Long deviceId)
    {
        return busDeviceMapper.selectBusDeviceByDeviceId(deviceId);
    }

    /**
     * 查询充电桩设备列表
     * 
     * @param busDevice 充电桩设备
     * @return 充电桩设备
     */
    @Override
    public List<BusDevice> selectBusDeviceList(BusDevice busDevice)
    {
        return busDeviceMapper.selectBusDeviceList(busDevice);
    }

    /**
     * 新增充电桩设备
     * 
     * @param busDevice 充电桩设备
     * @return 结果
     */
    @Override
    public int insertBusDevice(BusDevice busDevice)
    {
        busDevice.setCreateTime(DateUtils.getNowDate());
        return busDeviceMapper.insertBusDevice(busDevice);
    }

    /**
     * 修改充电桩设备
     * 
     * @param busDevice 充电桩设备
     * @return 结果
     */
    @Override
    public int updateBusDevice(BusDevice busDevice)
    {
        busDevice.setUpdateTime(DateUtils.getNowDate());
        return busDeviceMapper.updateBusDevice(busDevice);
    }

    /**
     * 批量删除充电桩设备
     * 
     * @param deviceIds 需要删除的充电桩设备主键
     * @return 结果
     */
    @Override
    public int deleteBusDeviceByDeviceIds(Long[] deviceIds)
    {
        return busDeviceMapper.deleteBusDeviceByDeviceIds(deviceIds);
    }

    /**
     * 删除充电桩设备信息
     * 
     * @param deviceId 充电桩设备主键
     * @return 结果
     */
    @Override
    public int deleteBusDeviceByDeviceId(Long deviceId)
    {
        return busDeviceMapper.deleteBusDeviceByDeviceId(deviceId);
    }

    /**
     * 统计设备状态数量
     *
     * @return 统计结果
     */
    @Override
    public List<Map<String, Object>> selectDeviceStatusCount()
    {
        return busDeviceMapper.selectDeviceStatusCount();
    }
}
