package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusStrategy;

/**
 * 智能调度策略Service接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface IBusStrategyService 
{
    /**
     * 查询智能调度策略
     * 
     * @param strategyId 智能调度策略主键
     * @return 智能调度策略
     */
    public BusStrategy selectBusStrategyByStrategyId(Long strategyId);

    /**
     * 查询智能调度策略列表
     * 
     * @param busStrategy 智能调度策略
     * @return 智能调度策略集合
     */
    public List<BusStrategy> selectBusStrategyList(BusStrategy busStrategy);

    /**
     * 新增智能调度策略
     * 
     * @param busStrategy 智能调度策略
     * @return 结果
     */
    public int insertBusStrategy(BusStrategy busStrategy);

    /**
     * 修改智能调度策略
     * 
     * @param busStrategy 智能调度策略
     * @return 结果
     */
    public int updateBusStrategy(BusStrategy busStrategy);

    /**
     * 批量删除智能调度策略
     * 
     * @param strategyIds 需要删除的智能调度策略主键集合
     * @return 结果
     */
    public int deleteBusStrategyByStrategyIds(Long[] strategyIds);

    /**
     * 删除智能调度策略信息
     * 
     * @param strategyId 智能调度策略主键
     * @return 结果
     */
    public int deleteBusStrategyByStrategyId(Long strategyId);
}
