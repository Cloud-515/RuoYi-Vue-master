package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusStation;

/**
 * 充电站场Service接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface IBusStationService 
{
    /**
     * 查询充电站场
     * 
     * @param stationId 充电站场主键
     * @return 充电站场
     */
    public BusStation selectBusStationByStationId(Long stationId);

    /**
     * 查询充电站场列表
     * 
     * @param busStation 充电站场
     * @return 充电站场集合
     */
    public List<BusStation> selectBusStationList(BusStation busStation);

    /**
     * 新增充电站场
     * 
     * @param busStation 充电站场
     * @return 结果
     */
    public int insertBusStation(BusStation busStation);

    /**
     * 修改充电站场
     * 
     * @param busStation 充电站场
     * @return 结果
     */
    public int updateBusStation(BusStation busStation);

    /**
     * 批量删除充电站场
     * 
     * @param stationIds 需要删除的充电站场主键集合
     * @return 结果
     */
    public int deleteBusStationByStationIds(Long[] stationIds);

    /**
     * 删除充电站场信息
     * 
     * @param stationId 充电站场主键
     * @return 结果
     */
    public int deleteBusStationByStationId(Long stationId);
}
