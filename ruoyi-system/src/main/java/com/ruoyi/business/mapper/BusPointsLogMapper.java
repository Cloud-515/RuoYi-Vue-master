package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusPointsLog;

/**
 * 积分流水Mapper接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface BusPointsLogMapper 
{
    /**
     * 查询积分流水
     * 
     * @param logId 积分流水主键
     * @return 积分流水
     */
    public BusPointsLog selectBusPointsLogByLogId(Long logId);

    /**
     * 查询积分流水列表
     * 
     * @param busPointsLog 积分流水
     * @return 积分流水集合
     */
    public List<BusPointsLog> selectBusPointsLogList(BusPointsLog busPointsLog);

    /**
     * 新增积分流水
     * 
     * @param busPointsLog 积分流水
     * @return 结果
     */
    public int insertBusPointsLog(BusPointsLog busPointsLog);

    /**
     * 修改积分流水
     * 
     * @param busPointsLog 积分流水
     * @return 结果
     */
    public int updateBusPointsLog(BusPointsLog busPointsLog);

    /**
     * 删除积分流水
     * 
     * @param logId 积分流水主键
     * @return 结果
     */
    public int deleteBusPointsLogByLogId(Long logId);

    /**
     * 批量删除积分流水
     * 
     * @param logIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusPointsLogByLogIds(Long[] logIds);
}
