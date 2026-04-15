package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusRegion;

/**
 * 城市区域配置Service接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface IBusRegionService 
{
    /**
     * 查询城市区域配置
     * 
     * @param regionId 城市区域配置主键
     * @return 城市区域配置
     */
    public BusRegion selectBusRegionByRegionId(Long regionId);

    /**
     * 查询城市区域配置列表
     * 
     * @param busRegion 城市区域配置
     * @return 城市区域配置集合
     */
    public List<BusRegion> selectBusRegionList(BusRegion busRegion);

    /**
     * 新增城市区域配置
     * 
     * @param busRegion 城市区域配置
     * @return 结果
     */
    public int insertBusRegion(BusRegion busRegion);

    /**
     * 修改城市区域配置
     * 
     * @param busRegion 城市区域配置
     * @return 结果
     */
    public int updateBusRegion(BusRegion busRegion);

    /**
     * 批量删除城市区域配置
     * 
     * @param regionIds 需要删除的城市区域配置主键集合
     * @return 结果
     */
    public int deleteBusRegionByRegionIds(Long[] regionIds);

    /**
     * 删除城市区域配置信息
     * 
     * @param regionId 城市区域配置主键
     * @return 结果
     */
    public int deleteBusRegionByRegionId(Long regionId);
}
