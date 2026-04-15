package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusMember;

/**
 * 会员信息Mapper接口
 * 
 * @author ruoyi
 * @date 2026-04-14
 */
public interface BusMemberMapper 
{
    /**
     * 查询会员信息
     * 
     * @param memberId 会员信息主键
     * @return 会员信息
     */
    public BusMember selectBusMemberByMemberId(Long memberId);

    /**
     * 查询会员信息列表
     * 
     * @param busMember 会员信息
     * @return 会员信息集合
     */
    public List<BusMember> selectBusMemberList(BusMember busMember);

    /**
     * 新增会员信息
     * 
     * @param busMember 会员信息
     * @return 结果
     */
    public int insertBusMember(BusMember busMember);

    /**
     * 修改会员信息
     * 
     * @param busMember 会员信息
     * @return 结果
     */
    public int updateBusMember(BusMember busMember);

    /**
     * 删除会员信息
     * 
     * @param memberId 会员信息主键
     * @return 结果
     */
    public int deleteBusMemberByMemberId(Long memberId);

    /**
     * 批量删除会员信息
     * 
     * @param memberIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusMemberByMemberIds(Long[] memberIds);
}
