package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusOperator;

/**
 * 运营商管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface BusOperatorMapper 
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
     * 删除运营商管理
     * 
     * @param operatorId 运营商管理主键
     * @return 结果
     */
    public int deleteBusOperatorByOperatorId(Long operatorId);

    /**
     * 批量删除运营商管理
     * 
     * @param operatorIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusOperatorByOperatorIds(Long[] operatorIds);
}
