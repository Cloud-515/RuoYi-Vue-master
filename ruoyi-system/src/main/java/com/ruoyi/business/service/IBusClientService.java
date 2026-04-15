package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusClient;

/**
 * 合作企业客户Service接口
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public interface IBusClientService 
{
    /**
     * 查询合作企业客户
     * 
     * @param clientId 合作企业客户主键
     * @return 合作企业客户
     */
    public BusClient selectBusClientByClientId(Long clientId);

    /**
     * 查询合作企业客户列表
     * 
     * @param busClient 合作企业客户
     * @return 合作企业客户集合
     */
    public List<BusClient> selectBusClientList(BusClient busClient);

    /**
     * 新增合作企业客户
     * 
     * @param busClient 合作企业客户
     * @return 结果
     */
    public int insertBusClient(BusClient busClient);

    /**
     * 修改合作企业客户
     * 
     * @param busClient 合作企业客户
     * @return 结果
     */
    public int updateBusClient(BusClient busClient);

    /**
     * 批量删除合作企业客户
     * 
     * @param clientIds 需要删除的合作企业客户主键集合
     * @return 结果
     */
    public int deleteBusClientByClientIds(Long[] clientIds);

    /**
     * 删除合作企业客户信息
     * 
     * @param clientId 合作企业客户主键
     * @return 结果
     */
    public int deleteBusClientByClientId(Long clientId);
}
