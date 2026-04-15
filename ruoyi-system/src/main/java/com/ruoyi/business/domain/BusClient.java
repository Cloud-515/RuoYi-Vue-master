package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 合作企业客户对象 bus_client
 * 
 * @author ruoyi
 * @date 2026-04-15
 */
public class BusClient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 企业ID */
    private Long clientId;

    /** 企业名称 */
    @Excel(name = "企业名称")
    private String clientName;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactPerson;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String contactPhone;

    /** 协议折扣(如0.85) */
    @Excel(name = "协议折扣(如0.85)")
    private BigDecimal agreementPrice;

    /** 状态（0活跃 1合约到期） */
    @Excel(name = "状态", readConverterExp = "0=活跃,1=合约到期")
    private String status;

    public void setClientId(Long clientId) 
    {
        this.clientId = clientId;
    }

    public Long getClientId() 
    {
        return clientId;
    }

    public void setClientName(String clientName) 
    {
        this.clientName = clientName;
    }

    public String getClientName() 
    {
        return clientName;
    }

    public void setContactPerson(String contactPerson) 
    {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() 
    {
        return contactPerson;
    }

    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }

    public void setAgreementPrice(BigDecimal agreementPrice) 
    {
        this.agreementPrice = agreementPrice;
    }

    public BigDecimal getAgreementPrice() 
    {
        return agreementPrice;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("clientId", getClientId())
            .append("clientName", getClientName())
            .append("contactPerson", getContactPerson())
            .append("contactPhone", getContactPhone())
            .append("agreementPrice", getAgreementPrice())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
