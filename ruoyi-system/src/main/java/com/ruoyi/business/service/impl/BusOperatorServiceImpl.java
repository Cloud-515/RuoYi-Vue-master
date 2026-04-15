package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusOperatorMapper;
import com.ruoyi.system.domain.BusOperator;
import com.ruoyi.system.service.IBusOperatorService;

/**
 * 运营商管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusOperatorServiceImpl implements IBusOperatorService 
{
    @Autowired
    private BusOperatorMapper busOperatorMapper;

    /**
     * 查询运营商管理
     * 
     * @param operatorId 运营商管理主键
     * @return 运营商管理
     */
    @Override
    public BusOperator selectBusOperatorByOperatorId(Long operatorId)
    {
        return busOperatorMapper.selectBusOperatorByOperatorId(operatorId);
    }

    /**
     * 查询运营商管理列表
     * 
     * @param busOperator 运营商管理
     * @return 运营商管理
     */
    @Override
    public List<BusOperator> selectBusOperatorList(BusOperator busOperator)
    {
        return busOperatorMapper.selectBusOperatorList(busOperator);
    }

    /**
     * 新增运营商管理
     * 
     * @param busOperator 运营商管理
     * @return 结果
     */
    @Override
    public int insertBusOperator(BusOperator busOperator)
    {
        busOperator.setCreateTime(DateUtils.getNowDate());
        return busOperatorMapper.insertBusOperator(busOperator);
    }

    /**
     * 修改运营商管理
     * 
     * @param busOperator 运营商管理
     * @return 结果
     */
    @Override
    public int updateBusOperator(BusOperator busOperator)
    {
        return busOperatorMapper.updateBusOperator(busOperator);
    }

    /**
     * 批量删除运营商管理
     * 
     * @param operatorIds 需要删除的运营商管理主键
     * @return 结果
     */
    @Override
    public int deleteBusOperatorByOperatorIds(Long[] operatorIds)
    {
        return busOperatorMapper.deleteBusOperatorByOperatorIds(operatorIds);
    }

    /**
     * 删除运营商管理信息
     * 
     * @param operatorId 运营商管理主键
     * @return 结果
     */
    @Override
    public int deleteBusOperatorByOperatorId(Long operatorId)
    {
        return busOperatorMapper.deleteBusOperatorByOperatorId(operatorId);
    }
}
