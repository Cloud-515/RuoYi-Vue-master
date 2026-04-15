package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.BusDevice;

/**
 * 充电桩设备Service接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface IBusDeviceService 
{
    /**
     * 查询充电桩设备
     * 
     * @param deviceId 充电桩设备主键
     * @return 充电桩设备
     */
    public BusDevice selectBusDeviceByDeviceId(Long deviceId);

    /**
     * 查询充电桩设备列表
     * 
     * @param busDevice 充电桩设备
     * @return 充电桩设备集合
     */
    public List<BusDevice> selectBusDeviceList(BusDevice busDevice);

    /**
     * 新增充电桩设备
     * 
     * @param busDevice 充电桩设备
     * @return 结果
     */
    public int insertBusDevice(BusDevice busDevice);

    /**
     * 修改充电桩设备
     * 
     * @param busDevice 充电桩设备
     * @return 结果
     */
    public int updateBusDevice(BusDevice busDevice);

    /**
     * 批量删除充电桩设备
     * 
     * @param deviceIds 需要删除的充电桩设备主键集合
     * @return 结果
     */
    public int deleteBusDeviceByDeviceIds(Long[] deviceIds);

    /**
     * 删除充电桩设备信息
     * 
     * @param deviceId 充电桩设备主键
     * @return 结果
     */
    public int deleteBusDeviceByDeviceId(Long deviceId);

    /**
     * 统计设备状态数量
     *
     * @return 统计结果
     */
    public List<Map<String, Object>> selectDeviceStatusCount();
}
