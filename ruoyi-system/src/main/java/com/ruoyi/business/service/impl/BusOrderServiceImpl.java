package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusOrderMapper;
import com.ruoyi.system.domain.BusOrder;
import com.ruoyi.system.service.IBusOrderService;

/**
 * 充电订单流水Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
@Service
public class BusOrderServiceImpl implements IBusOrderService 
{
    @Autowired
    private BusOrderMapper busOrderMapper;

    /**
     * 查询充电订单流水
     * 
     * @param orderId 充电订单流水主键
     * @return 充电订单流水
     */
    @Override
    public BusOrder selectBusOrderByOrderId(Long orderId)
    {
        return busOrderMapper.selectBusOrderByOrderId(orderId);
    }

    /**
     * 查询充电订单流水列表
     * 
     * @param busOrder 充电订单流水
     * @return 充电订单流水
     */
    @Override
    public List<BusOrder> selectBusOrderList(BusOrder busOrder)
    {
        return busOrderMapper.selectBusOrderList(busOrder);
    }

    /**
     * 新增充电订单流水
     * 
     * @param busOrder 充电订单流水
     * @return 结果
     */
    @Override
    public int insertBusOrder(BusOrder busOrder)
    {
        busOrder.setCreateTime(DateUtils.getNowDate());
        return busOrderMapper.insertBusOrder(busOrder);
    }

    /**
     * 修改充电订单流水
     * 
     * @param busOrder 充电订单流水
     * @return 结果
     */
    @Override
    public int updateBusOrder(BusOrder busOrder)
    {
        return busOrderMapper.updateBusOrder(busOrder);
    }

    /**
     * 批量删除充电订单流水
     * 
     * @param orderIds 需要删除的充电订单流水主键
     * @return 结果
     */
    @Override
    public int deleteBusOrderByOrderIds(Long[] orderIds)
    {
        return busOrderMapper.deleteBusOrderByOrderIds(orderIds);
    }

    /**
     * 删除充电订单流水信息
     * 
     * @param orderId 充电订单流水主键
     * @return 结果
     */
    @Override
    public int deleteBusOrderByOrderId(Long orderId)
    {
        return busOrderMapper.deleteBusOrderByOrderId(orderId);
    }

    /**
     * 统计最近7天每天订单总收入
     *
     * @return 统计结果
     */
    @Override
    public List<Map<String, Object>> selectOrderStatisticsLast7Days()
    {
        List<Map<String, Object>> dbStatistics = busOrderMapper.selectOrderStatisticsLast7Days();
        Map<String, Object> statisticMap = new LinkedHashMap<>();
        for (Map<String, Object> item : dbStatistics)
        {
            statisticMap.put(String.valueOf(item.get("orderDate")), item.get("totalIncome"));
        }

        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 6; i >= 0; i--)
        {
            String date = LocalDate.now().minusDays(i).toString();
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("date", date);
            row.put("income", statisticMap.getOrDefault(date, BigDecimal.ZERO));
            result.add(row);
        }
        return result;
    }
}
