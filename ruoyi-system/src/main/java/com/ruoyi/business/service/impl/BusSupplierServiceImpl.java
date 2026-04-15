package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusSupplierMapper;
import com.ruoyi.system.domain.BusSupplier;
import com.ruoyi.system.service.IBusSupplierService;

/**
 * 设备供应商管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusSupplierServiceImpl implements IBusSupplierService 
{
    @Autowired
    private BusSupplierMapper busSupplierMapper;

    /**
     * 查询设备供应商管理
     * 
     * @param supplierId 设备供应商管理主键
     * @return 设备供应商管理
     */
    @Override
    public BusSupplier selectBusSupplierBySupplierId(Long supplierId)
    {
        return busSupplierMapper.selectBusSupplierBySupplierId(supplierId);
    }

    /**
     * 查询设备供应商管理列表
     * 
     * @param busSupplier 设备供应商管理
     * @return 设备供应商管理
     */
    @Override
    public List<BusSupplier> selectBusSupplierList(BusSupplier busSupplier)
    {
        return busSupplierMapper.selectBusSupplierList(busSupplier);
    }

    /**
     * 新增设备供应商管理
     * 
     * @param busSupplier 设备供应商管理
     * @return 结果
     */
    @Override
    public int insertBusSupplier(BusSupplier busSupplier)
    {
        return busSupplierMapper.insertBusSupplier(busSupplier);
    }

    /**
     * 修改设备供应商管理
     * 
     * @param busSupplier 设备供应商管理
     * @return 结果
     */
    @Override
    public int updateBusSupplier(BusSupplier busSupplier)
    {
        return busSupplierMapper.updateBusSupplier(busSupplier);
    }

    /**
     * 批量删除设备供应商管理
     * 
     * @param supplierIds 需要删除的设备供应商管理主键
     * @return 结果
     */
    @Override
    public int deleteBusSupplierBySupplierIds(Long[] supplierIds)
    {
        return busSupplierMapper.deleteBusSupplierBySupplierIds(supplierIds);
    }

    /**
     * 删除设备供应商管理信息
     * 
     * @param supplierId 设备供应商管理主键
     * @return 结果
     */
    @Override
    public int deleteBusSupplierBySupplierId(Long supplierId)
    {
        return busSupplierMapper.deleteBusSupplierBySupplierId(supplierId);
    }
}
