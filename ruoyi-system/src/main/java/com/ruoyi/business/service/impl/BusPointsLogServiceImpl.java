package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusPointsLogMapper;
import com.ruoyi.system.domain.BusPointsLog;
import com.ruoyi.system.service.IBusPointsLogService;

/**
 * 积分流水Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusPointsLogServiceImpl implements IBusPointsLogService 
{
    @Autowired
    private BusPointsLogMapper busPointsLogMapper;

    /**
     * 查询积分流水
     * 
     * @param logId 积分流水主键
     * @return 积分流水
     */
    @Override
    public BusPointsLog selectBusPointsLogByLogId(Long logId)
    {
        return busPointsLogMapper.selectBusPointsLogByLogId(logId);
    }

    /**
     * 查询积分流水列表
     * 
     * @param busPointsLog 积分流水
     * @return 积分流水
     */
    @Override
    public List<BusPointsLog> selectBusPointsLogList(BusPointsLog busPointsLog)
    {
        return busPointsLogMapper.selectBusPointsLogList(busPointsLog);
    }

    /**
     * 新增积分流水
     * 
     * @param busPointsLog 积分流水
     * @return 结果
     */
    @Override
    public int insertBusPointsLog(BusPointsLog busPointsLog)
    {
        busPointsLog.setCreateTime(DateUtils.getNowDate());
        return busPointsLogMapper.insertBusPointsLog(busPointsLog);
    }

    /**
     * 修改积分流水
     * 
     * @param busPointsLog 积分流水
     * @return 结果
     */
    @Override
    public int updateBusPointsLog(BusPointsLog busPointsLog)
    {
        return busPointsLogMapper.updateBusPointsLog(busPointsLog);
    }

    /**
     * 批量删除积分流水
     * 
     * @param logIds 需要删除的积分流水主键
     * @return 结果
     */
    @Override
    public int deleteBusPointsLogByLogIds(Long[] logIds)
    {
        return busPointsLogMapper.deleteBusPointsLogByLogIds(logIds);
    }

    /**
     * 删除积分流水信息
     * 
     * @param logId 积分流水主键
     * @return 结果
     */
    @Override
    public int deleteBusPointsLogByLogId(Long logId)
    {
        return busPointsLogMapper.deleteBusPointsLogByLogId(logId);
    }
}
