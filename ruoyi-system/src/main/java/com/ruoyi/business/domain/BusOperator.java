package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 运营商管理对象 bus_operator
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public class BusOperator extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 运营商ID */
    private Long operatorId;

    /** 运营商名称 */
    @Excel(name = "运营商名称")
    private String operatorName;

    /** 营业执照号 */
    @Excel(name = "营业执照号")
    private String licenseNo;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactName;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String contactPhone;

    /** 分润比例(%) */
    @Excel(name = "分润比例(%)")
    private BigDecimal shareRatio;

    /** 状态（0正常 1审核中 2停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=审核中,2=停用")
    private String status;

    public void setOperatorId(Long operatorId) 
    {
        this.operatorId = operatorId;
    }

    public Long getOperatorId() 
    {
        return operatorId;
    }

    public void setOperatorName(String operatorName) 
    {
        this.operatorName = operatorName;
    }

    public String getOperatorName() 
    {
        return operatorName;
    }

    public void setLicenseNo(String licenseNo) 
    {
        this.licenseNo = licenseNo;
    }

    public String getLicenseNo() 
    {
        return licenseNo;
    }

    public void setContactName(String contactName) 
    {
        this.contactName = contactName;
    }

    public String getContactName() 
    {
        return contactName;
    }

    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }

    public void setShareRatio(BigDecimal shareRatio) 
    {
        this.shareRatio = shareRatio;
    }

    public BigDecimal getShareRatio() 
    {
        return shareRatio;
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
            .append("operatorId", getOperatorId())
            .append("operatorName", getOperatorName())
            .append("licenseNo", getLicenseNo())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("shareRatio", getShareRatio())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
