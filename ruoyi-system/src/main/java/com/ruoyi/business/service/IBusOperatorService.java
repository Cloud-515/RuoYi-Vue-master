package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusOperator;

/**
 * 运营商管理Service接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface IBusOperatorService 
{
    /**
     * 查询运营商管理
     * 
     * @param operatorId 运营商管理主键
     * @return 运营商管理
     */
    public BusOperator selectBusOperatorByOperatorId(Long operatorId);

    /**
     * 查询运营商管理列表
     * 
     * @param busOperator 运营商管理
     * @return 运营商管理集合
     */
    public List<BusOperator> selectBusOperatorList(BusOperator busOperator);

    /**
     * 新增运营商管理
     * 
     * @param busOperator 运营商管理
     * @return 结果
     */
    public int insertBusOperator(BusOperator busOperator);

    /**
     * 修改运营商管理
     * 
     * @param busOperator 运营商管理
     * @return 结果
     */
    public int updateBusOperator(BusOperator busOperator);

    /**
     * 批量删除运营商管理
     * 
     * @param operatorIds 需要删除的运营商管理主键集合
     * @return 结果
     */
    public int deleteBusOperatorByOperatorIds(Long[] operatorIds);

    /**
     * 删除运营商管理信息
     * 
     * @param operatorId 运营商管理主键
     * @return 结果
     */
    public int deleteBusOperatorByOperatorId(Long operatorId);
}
