package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusClientMapper;
import com.ruoyi.system.domain.BusClient;
import com.ruoyi.system.service.IBusClientService;

/**
 * 合作企业客户Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
@Service
public class BusClientServiceImpl implements IBusClientService 
{
    @Autowired
    private BusClientMapper busClientMapper;

    /**
     * 查询合作企业客户
     * 
     * @param clientId 合作企业客户主键
     * @return 合作企业客户
     */
    @Override
    public BusClient selectBusClientByClientId(Long clientId)
    {
        return busClientMapper.selectBusClientByClientId(clientId);
    }

    /**
     * 查询合作企业客户列表
     * 
     * @param busClient 合作企业客户
     * @return 合作企业客户
     */
    @Override
    public List<BusClient> selectBusClientList(BusClient busClient)
    {
        return busClientMapper.selectBusClientList(busClient);
    }

    /**
     * 新增合作企业客户
     * 
     * @param busClient 合作企业客户
     * @return 结果
     */
    @Override
    public int insertBusClient(BusClient busClient)
    {
        busClient.setCreateTime(DateUtils.getNowDate());
        return busClientMapper.insertBusClient(busClient);
    }

    /**
     * 修改合作企业客户
     * 
     * @param busClient 合作企业客户
     * @return 结果
     */
    @Override
    public int updateBusClient(BusClient busClient)
    {
        return busClientMapper.updateBusClient(busClient);
    }

    /**
     * 批量删除合作企业客户
     * 
     * @param clientIds 需要删除的合作企业客户主键
     * @return 结果
     */
    @Override
    public int deleteBusClientByClientIds(Long[] clientIds)
    {
        return busClientMapper.deleteBusClientByClientIds(clientIds);
    }

    /**
     * 删除合作企业客户信息
     * 
     * @param clientId 合作企业客户主键
     * @return 结果
     */
    @Override
    public int deleteBusClientByClientId(Long clientId)
    {
        return busClientMapper.deleteBusClientByClientId(clientId);
    }
}
