package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusStrategyMapper;
import com.ruoyi.system.domain.BusStrategy;
import com.ruoyi.system.service.IBusStrategyService;

/**
 * 智能调度策略Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusStrategyServiceImpl implements IBusStrategyService 
{
    @Autowired
    private BusStrategyMapper busStrategyMapper;

    /**
     * 查询智能调度策略
     * 
     * @param strategyId 智能调度策略主键
     * @return 智能调度策略
     */
    @Override
    public BusStrategy selectBusStrategyByStrategyId(Long strategyId)
    {
        return busStrategyMapper.selectBusStrategyByStrategyId(strategyId);
    }

    /**
     * 查询智能调度策略列表
     * 
     * @param busStrategy 智能调度策略
     * @return 智能调度策略
     */
    @Override
    public List<BusStrategy> selectBusStrategyList(BusStrategy busStrategy)
    {
        return busStrategyMapper.selectBusStrategyList(busStrategy);
    }

    /**
     * 新增智能调度策略
     * 
     * @param busStrategy 智能调度策略
     * @return 结果
     */
    @Override
    public int insertBusStrategy(BusStrategy busStrategy)
    {
        return busStrategyMapper.insertBusStrategy(busStrategy);
    }

    /**
     * 修改智能调度策略
     * 
     * @param busStrategy 智能调度策略
     * @return 结果
     */
    @Override
    public int updateBusStrategy(BusStrategy busStrategy)
    {
        return busStrategyMapper.updateBusStrategy(busStrategy);
    }

    /**
     * 批量删除智能调度策略
     * 
     * @param strategyIds 需要删除的智能调度策略主键
     * @return 结果
     */
    @Override
    public int deleteBusStrategyByStrategyIds(Long[] strategyIds)
    {
        return busStrategyMapper.deleteBusStrategyByStrategyIds(strategyIds);
    }

    /**
     * 删除智能调度策略信息
     * 
     * @param strategyId 智能调度策略主键
     * @return 结果
     */
    @Override
    public int deleteBusStrategyByStrategyId(Long strategyId)
    {
        return busStrategyMapper.deleteBusStrategyByStrategyId(strategyId);
    }
}
