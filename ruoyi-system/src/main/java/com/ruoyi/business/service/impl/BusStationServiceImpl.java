package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusStationMapper;
import com.ruoyi.system.domain.BusStation;
import com.ruoyi.system.service.IBusStationService;

/**
 * 充电站场Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusStationServiceImpl implements IBusStationService 
{
    @Autowired
    private BusStationMapper busStationMapper;

    /**
     * 查询充电站场
     * 
     * @param stationId 充电站场主键
     * @return 充电站场
     */
    @Override
    public BusStation selectBusStationByStationId(Long stationId)
    {
        return busStationMapper.selectBusStationByStationId(stationId);
    }

    /**
     * 查询充电站场列表
     * 
     * @param busStation 充电站场
     * @return 充电站场
     */
    @Override
    public List<BusStation> selectBusStationList(BusStation busStation)
    {
        return busStationMapper.selectBusStationList(busStation);
    }

    /**
     * 新增充电站场
     * 
     * @param busStation 充电站场
     * @return 结果
     */
    @Override
    public int insertBusStation(BusStation busStation)
    {
        busStation.setCreateTime(DateUtils.getNowDate());
        return busStationMapper.insertBusStation(busStation);
    }

    /**
     * 修改充电站场
     * 
     * @param busStation 充电站场
     * @return 结果
     */
    @Override
    public int updateBusStation(BusStation busStation)
    {
        busStation.setUpdateTime(DateUtils.getNowDate());
        return busStationMapper.updateBusStation(busStation);
    }

    /**
     * 批量删除充电站场
     * 
     * @param stationIds 需要删除的充电站场主键
     * @return 结果
     */
    @Override
    public int deleteBusStationByStationIds(Long[] stationIds)
    {
        return busStationMapper.deleteBusStationByStationIds(stationIds);
    }

    /**
     * 删除充电站场信息
     * 
     * @param stationId 充电站场主键
     * @return 结果
     */
    @Override
    public int deleteBusStationByStationId(Long stationId)
    {
        return busStationMapper.deleteBusStationByStationId(stationId);
    }
}
