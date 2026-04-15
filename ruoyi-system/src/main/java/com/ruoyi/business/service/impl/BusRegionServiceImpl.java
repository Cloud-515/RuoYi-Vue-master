package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusRegionMapper;
import com.ruoyi.system.domain.BusRegion;
import com.ruoyi.system.service.IBusRegionService;

/**
 * 城市区域配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusRegionServiceImpl implements IBusRegionService 
{
    @Autowired
    private BusRegionMapper busRegionMapper;

    /**
     * 查询城市区域配置
     * 
     * @param regionId 城市区域配置主键
     * @return 城市区域配置
     */
    @Override
    public BusRegion selectBusRegionByRegionId(Long regionId)
    {
        return busRegionMapper.selectBusRegionByRegionId(regionId);
    }

    /**
     * 查询城市区域配置列表
     * 
     * @param busRegion 城市区域配置
     * @return 城市区域配置
     */
    @Override
    public List<BusRegion> selectBusRegionList(BusRegion busRegion)
    {
        return busRegionMapper.selectBusRegionList(busRegion);
    }

    /**
     * 新增城市区域配置
     * 
     * @param busRegion 城市区域配置
     * @return 结果
     */
    @Override
    public int insertBusRegion(BusRegion busRegion)
    {
        busRegion.setCreateTime(DateUtils.getNowDate());
        return busRegionMapper.insertBusRegion(busRegion);
    }

    /**
     * 修改城市区域配置
     * 
     * @param busRegion 城市区域配置
     * @return 结果
     */
    @Override
    public int updateBusRegion(BusRegion busRegion)
    {
        return busRegionMapper.updateBusRegion(busRegion);
    }

    /**
     * 批量删除城市区域配置
     * 
     * @param regionIds 需要删除的城市区域配置主键
     * @return 结果
     */
    @Override
    public int deleteBusRegionByRegionIds(Long[] regionIds)
    {
        return busRegionMapper.deleteBusRegionByRegionIds(regionIds);
    }

    /**
     * 删除城市区域配置信息
     * 
     * @param regionId 城市区域配置主键
     * @return 结果
     */
    @Override
    public int deleteBusRegionByRegionId(Long regionId)
    {
        return busRegionMapper.deleteBusRegionByRegionId(regionId);
    }
}
