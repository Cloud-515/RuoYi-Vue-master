package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusPointsLog;

/**
 * 积分流水Service接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface IBusPointsLogService 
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
     * 批量删除积分流水
     * 
     * @param logIds 需要删除的积分流水主键集合
     * @return 结果
     */
    public int deleteBusPointsLogByLogIds(Long[] logIds);

    /**
     * 删除积分流水信息
     * 
     * @param logId 积分流水主键
     * @return 结果
     */
    public int deleteBusPointsLogByLogId(Long logId);
}
