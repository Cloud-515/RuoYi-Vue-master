package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.BusOrder;

/**
 * 充电订单流水Service接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface IBusOrderService 
{
    /**
     * 查询充电订单流水
     * 
     * @param orderId 充电订单流水主键
     * @return 充电订单流水
     */
    public BusOrder selectBusOrderByOrderId(Long orderId);

    /**
     * 查询充电订单流水列表
     * 
     * @param busOrder 充电订单流水
     * @return 充电订单流水集合
     */
    public List<BusOrder> selectBusOrderList(BusOrder busOrder);

    /**
     * 新增充电订单流水
     * 
     * @param busOrder 充电订单流水
     * @return 结果
     */
    public int insertBusOrder(BusOrder busOrder);

    /**
     * 修改充电订单流水
     * 
     * @param busOrder 充电订单流水
     * @return 结果
     */
    public int updateBusOrder(BusOrder busOrder);

    /**
     * 批量删除充电订单流水
     * 
     * @param orderIds 需要删除的充电订单流水主键集合
     * @return 结果
     */
    public int deleteBusOrderByOrderIds(Long[] orderIds);

    /**
     * 删除充电订单流水信息
     * 
     * @param orderId 充电订单流水主键
     * @return 结果
     */
    public int deleteBusOrderByOrderId(Long orderId);

    /**
     * 统计最近7天每天订单总收入
     *
     * @return 统计结果
     */
    public List<Map<String, Object>> selectOrderStatisticsLast7Days();
}
