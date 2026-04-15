package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusSupplier;

/**
 * 设备供应商管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface BusSupplierMapper 
{
    /**
     * 查询设备供应商管理
     * 
     * @param supplierId 设备供应商管理主键
     * @return 设备供应商管理
     */
    public BusSupplier selectBusSupplierBySupplierId(Long supplierId);

    /**
     * 查询设备供应商管理列表
     * 
     * @param busSupplier 设备供应商管理
     * @return 设备供应商管理集合
     */
    public List<BusSupplier> selectBusSupplierList(BusSupplier busSupplier);

    /**
     * 新增设备供应商管理
     * 
     * @param busSupplier 设备供应商管理
     * @return 结果
     */
    public int insertBusSupplier(BusSupplier busSupplier);

    /**
     * 修改设备供应商管理
     * 
     * @param busSupplier 设备供应商管理
     * @return 结果
     */
    public int updateBusSupplier(BusSupplier busSupplier);

    /**
     * 删除设备供应商管理
     * 
     * @param supplierId 设备供应商管理主键
     * @return 结果
     */
    public int deleteBusSupplierBySupplierId(Long supplierId);

    /**
     * 批量删除设备供应商管理
     * 
     * @param supplierIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusSupplierBySupplierIds(Long[] supplierIds);
}
